package com.jarvis.topper.ui.screens.registration

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jarvis.topper.data.repository.StudentRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

data class RegistrationState(
    val name: String = "",
    val heroName: String = "",
    val classLevel: String = "",
    val board: String = "",
    val subjects: Set<String> = emptySet(),
    val language: String = "Hindi",
    val isSaving: Boolean = false,
    val error: String? = null
) {
    val isValid: Boolean
        get() = name.isNotBlank() && classLevel.isNotBlank() && board.isNotBlank() && subjects.isNotEmpty()
}

@HiltViewModel
class RegistrationViewModel @Inject constructor(
    private val repository: StudentRepository
) : ViewModel() {
    private val mutableState = MutableStateFlow(RegistrationState())
    val state: StateFlow<RegistrationState> = mutableState.asStateFlow()

    fun update(transform: (RegistrationState) -> RegistrationState) = mutableState.update(transform)

    fun createProfile(onCreated: () -> Unit) {
        val form = mutableState.value
        if (!form.isValid || form.isSaving) return
        viewModelScope.launch {
            mutableState.update { it.copy(isSaving = true, error = null) }
            try {
                repository.createStudent(
                    name = form.name.trim(),
                    classLevel = form.classLevel,
                    board = form.board,
                    subjects = form.subjects.joinToString(","),
                    isGuest = false,
                    heroName = form.heroName.trim(),
                    preferredLanguage = form.language
                )
                onCreated()
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: Exception) {
                mutableState.update { it.copy(isSaving = false, error = exception.message ?: "Could not save your profile.") }
            }
        }
    }

    fun createGuestProfile(onCreated: () -> Unit) {
        viewModelScope.launch {
            mutableState.update { it.copy(isSaving = true, error = null) }
            try {
                repository.createGuestProfile()
                onCreated()
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: Exception) {
                mutableState.update { it.copy(isSaving = false, error = exception.message ?: "Could not create guest profile.") }
            }
        }
    }
}
