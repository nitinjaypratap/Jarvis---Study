package com.jarvis.topper.ui.screens.boot

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jarvis.topper.data.repository.StudentRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class BootState(
    val isCheckingProfile: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class BootViewModel @Inject constructor(
    private val repository: StudentRepository
) : ViewModel() {
    private val mutableState = MutableStateFlow(BootState())
    val state = mutableState.asStateFlow()

    fun continueToAcademy(onProfileChecked: (hasProfile: Boolean) -> Unit) {
        if (mutableState.value.isCheckingProfile) return
        viewModelScope.launch {
            mutableState.update { it.copy(isCheckingProfile = true, error = null) }
            try {
                onProfileChecked(repository.getActiveStudent() != null)
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: Exception) {
                mutableState.update {
                    it.copy(error = exception.message ?: "Could not load your profile.")
                }
            } finally {
                mutableState.update { it.copy(isCheckingProfile = false) }
            }
        }
    }
}
