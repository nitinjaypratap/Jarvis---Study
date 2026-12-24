package com.jarvis.topper.ui.screens.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jarvis.topper.data.local.entity.StudentEntity
import com.jarvis.topper.data.repository.StudentRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class SettingsViewModel @Inject constructor(private val repository: StudentRepository) : ViewModel() {
    val student: StateFlow<StudentEntity?> =
        repository.observeActiveStudent().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    fun saveProfile(name: String, heroName: String, classLevel: String, board: String) {
        viewModelScope.launch {
            val current = repository.getActiveStudent() ?: return@launch
            repository.updateStudent(current.copy(name = name, heroName = heroName, classLevel = classLevel, board = board))
        }
    }

    fun updatePreferredLanguage(language: String) {
        viewModelScope.launch {
            val current = repository.getActiveStudent() ?: return@launch
            repository.updateStudent(current.copy(preferredLanguage = language))
        }
    }

    fun deleteAll(onDeleted: () -> Unit) {
        viewModelScope.launch {
            repository.deleteAllStudents()
            onDeleted()
        }
    }
}
