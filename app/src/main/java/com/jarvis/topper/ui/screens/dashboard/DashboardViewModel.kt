package com.jarvis.topper.ui.screens.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jarvis.topper.data.local.entity.StudentEntity
import com.jarvis.topper.data.repository.StudentRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

@HiltViewModel
class DashboardViewModel @Inject constructor(repository: StudentRepository) : ViewModel() {
    val student: StateFlow<StudentEntity?> =
        repository.observeActiveStudent().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)
}
