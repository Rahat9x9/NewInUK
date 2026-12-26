package com.rahatgul.newinuk.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rahatgul.newinuk.data.model.*
import com.rahatgul.newinuk.data.repository.*
import com.rahatgul.newinuk.domain.DocumentExpiryMonitor
import com.rahatgul.newinuk.domain.SettlementChecklistGenerator
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.time.LocalDate
import javax.inject.Inject

data class MainUiState(
    val profile: UserProfile? = null,
    val tasks: List<ChecklistTask> = emptyList(),
    val documents: List<VaultDocument> = emptyList(),
    val loading: Boolean = true,
) {
    val progress: Float get() = SettlementChecklistGenerator.progress(tasks)
    val nextTasks: List<ChecklistTask> get() = tasks.filter { !it.done }.take(5)
    val expiryAlerts: List<ExpiryAlert>
        get() = DocumentExpiryMonitor.alerts(documents, LocalDate.now().toEpochDay())
    val language: AppLanguage get() = profile?.language ?: AppLanguage.ENGLISH
}

@HiltViewModel
class MainViewModel @Inject constructor(
    private val profiles: ProfileRepository,
    private val checklist: ChecklistRepository,
    private val documents: DocumentRepository,
) : ViewModel() {

    val state: StateFlow<MainUiState> = combine(
        profiles.observe(), checklist.observe(), documents.observe()
    ) { p, t, d -> MainUiState(p, t, d, loading = false) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), MainUiState())

    fun completeOnboarding(profile: UserProfile) = viewModelScope.launch {
        val ready = profile.copy(onboardingComplete = true)
        profiles.save(ready)
        checklist.regenerate(ready, state.value.tasks)
    }

    fun toggleTask(task: ChecklistTask) = viewModelScope.launch {
        checklist.setDone(task.id, !task.done)
    }

    fun setLanguage(lang: AppLanguage) = viewModelScope.launch {
        state.value.profile?.let { profiles.save(it.copy(language = lang)) }
    }

    fun saveDocument(doc: VaultDocument) = viewModelScope.launch { documents.save(doc) }
    fun deleteDocument(doc: VaultDocument) = viewModelScope.launch { documents.delete(doc) }
}
