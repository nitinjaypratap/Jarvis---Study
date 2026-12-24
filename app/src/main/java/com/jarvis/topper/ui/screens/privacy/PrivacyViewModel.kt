package com.jarvis.topper.ui.screens.privacy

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
class PrivacyViewModel @Inject constructor(private val repository: StudentRepository) : ViewModel() {
    val student: StateFlow<StudentEntity?> =
        repository.observeActiveStudent().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    fun deleteProfile(onDeleted: () -> Unit) {
        viewModelScope.launch {
            repository.deleteAllStudents()
            onDeleted()
        }
    }

    fun deleteStudyHistory() {
        // Phase 1 has no separate study-history table; profile data is retained.
    }
}
