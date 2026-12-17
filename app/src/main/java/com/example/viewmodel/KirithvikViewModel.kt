package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.ConsultancyBlueprintRepository
import com.example.data.LocalPreferencesStore
import com.example.model.AuditPhase
import com.example.model.CareerOffering
import com.example.model.ClientType
import com.example.model.ConsultationInquiry
import com.example.model.DiagnosticDimension
import com.example.model.EngagementOffer
import com.example.model.PillarCategory
import com.example.model.PracticePillar
import com.example.model.TestingPyramidLayer
import com.example.model.TrainingTrack
import java.util.UUID
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class AuditSubTab(val label: String) {
    BLUEPRINT("3-Phase Audit & Pyramid"),
    DIAGNOSTIC("QA Readiness Diagnostic")
}

enum class AcademySubTab(val label: String) {
    TRACKS("Training Tracks A–D"),
    CAREER("Career Launchpad")
}

data class BookingDraft(
    val isVisible: Boolean = false,
    val clientType: ClientType = ClientType.STARTUP,
    val engagementTitle: String = "Startup QA Audit & Roadmap",
    val fullName: String = "",
    val organizationOrRole: String = "",
    val email: String = "",
    val notes: String = "",
    val attachedDiagnosticSummary: String = "",
    val validationError: String? = null
)

data class KirithvikUiState(
    val leadershipCredentials: List<String> = ConsultancyBlueprintRepository.leadershipCredentials,
    val practicePillars: List<PracticePillar> = ConsultancyBlueprintRepository.practicePillars,
    val engagementOffers: List<EngagementOffer> = ConsultancyBlueprintRepository.engagementOffers,
    val auditPhases: List<AuditPhase> = ConsultancyBlueprintRepository.auditPhases,
    val testingPyramid: List<TestingPyramidLayer> = ConsultancyBlueprintRepository.startupTestingPyramid,
    val diagnosticDimensions: List<DiagnosticDimension> = ConsultancyBlueprintRepository.diagnosticDimensions,
    val careerOfferings: List<CareerOffering> = ConsultancyBlueprintRepository.careerOfferings,
    val trainingTracks: List<TrainingTrack> = ConsultancyBlueprintRepository.trainingTracks,
    val selectedPillarCategory: PillarCategory = PillarCategory.ALL,
    val expandedPillarNumber: Int? = 1,
    val selectedPyramidTier: Int = 1,
    val auditSubTab: AuditSubTab = AuditSubTab.BLUEPRINT,
    val academySubTab: AcademySubTab = AcademySubTab.TRACKS,
    val completedModuleIds: Set<String> = emptySet(),
    val diagnosticScores: Map<String, Int> = emptyMap(),
    val savedInquiries: List<ConsultationInquiry> = emptyList(),
    val bookingDraft: BookingDraft = BookingDraft(),
    val showSavedInquiriesSheet: Boolean = false,
    val lastSubmittedInquiry: ConsultationInquiry? = null
) {
    val filteredPillars: List<PracticePillar>
        get() = if (selectedPillarCategory == PillarCategory.ALL) {
            practicePillars
        } else {
            practicePillars.filter { it.category == selectedPillarCategory }
        }

    val totalTrainingModules: Int
        get() = trainingTracks.sumOf { it.modules.size }

    val completedTrainingCount: Int
        get() = completedModuleIds.size

    val diagnosticAnsweredCount: Int
        get() = diagnosticScores.size

    val diagnosticScorePercent: Int
        get() {
            if (diagnosticDimensions.isEmpty()) return 0
            val maxScore = diagnosticDimensions.size * 2
            val currentScore = diagnosticDimensions.sumOf { dim ->
                diagnosticScores[dim.id] ?: 0
            }
            return ((currentScore.toFloat() / maxScore.toFloat()) * 100f).toInt()
        }

    val diagnosticTierLabel: String
        get() = when {
            diagnosticAnsweredCount == 0 -> "Not Assessed"
            diagnosticScorePercent < 40 -> "High Regression Risk"
            diagnosticScorePercent < 75 -> "Scaling Bottleneck"
            else -> "Shift-Left Ready"
        }
}

class KirithvikViewModel(application: Application) : AndroidViewModel(application) {

    private val store = LocalPreferencesStore(application.applicationContext)

    private data class EphemeralUi(
        val selectedCategory: PillarCategory = PillarCategory.ALL,
        val expandedPillarNumber: Int? = 1,
        val selectedPyramidTier: Int = 1,
        val auditSubTab: AuditSubTab = AuditSubTab.BLUEPRINT,
        val academySubTab: AcademySubTab = AcademySubTab.TRACKS,
        val bookingDraft: BookingDraft = BookingDraft(),
        val showSavedInquiriesSheet: Boolean = false,
        val lastSubmittedInquiry: ConsultationInquiry? = null
    )

    private val ephemeralState = MutableStateFlow(EphemeralUi())

    val uiState: StateFlow<KirithvikUiState> = combine(
        ephemeralState,
        store.completedModulesFlow,
        store.diagnosticScoresFlow,
        store.savedInquiriesFlow
    ) { ephemeral, completedModules, diagnosticScores, inquiries ->
        KirithvikUiState(
            selectedPillarCategory = ephemeral.selectedCategory,
            expandedPillarNumber = ephemeral.expandedPillarNumber,
            selectedPyramidTier = ephemeral.selectedPyramidTier,
            auditSubTab = ephemeral.auditSubTab,
            academySubTab = ephemeral.academySubTab,
            completedModuleIds = completedModules,
            diagnosticScores = diagnosticScores,
            savedInquiries = inquiries,
            bookingDraft = ephemeral.bookingDraft,
            showSavedInquiriesSheet = ephemeral.showSavedInquiriesSheet,
            lastSubmittedInquiry = ephemeral.lastSubmittedInquiry
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = KirithvikUiState()
    )

    fun selectPillarCategory(category: PillarCategory) {
        ephemeralState.update { it.copy(selectedCategory = category) }
    }

    fun togglePillarExpanded(pillarNumber: Int) {
        ephemeralState.update {
            val next = if (it.expandedPillarNumber == pillarNumber) null else pillarNumber
            it.copy(expandedPillarNumber = next)
        }
    }

    fun selectPyramidTier(tier: Int) {
        ephemeralState.update { it.copy(selectedPyramidTier = tier) }
    }

    fun setAuditSubTab(tab: AuditSubTab) {
        ephemeralState.update { it.copy(auditSubTab = tab) }
    }

    fun setAcademySubTab(tab: AcademySubTab) {
        ephemeralState.update { it.copy(academySubTab = tab) }
    }

    fun toggleTrainingModule(moduleId: String) {
        viewModelScope.launch {
            store.toggleTrainingModule(moduleId)
        }
    }

    fun setDiagnosticAnswer(dimensionId: String, score: Int) {
        viewModelScope.launch {
            store.setDiagnosticAnswer(dimensionId, score)
        }
    }

    fun resetDiagnostic() {
        viewModelScope.launch {
            store.resetDiagnostic()
        }
    }

    fun openBookingSheet(
        engagementTitle: String = "Startup QA Audit & Roadmap",
        clientType: ClientType = ClientType.STARTUP,
        prefillNotes: String = "",
        attachedDiagnosticSummary: String = ""
    ) {
        ephemeralState.update {
            it.copy(
                bookingDraft = BookingDraft(
                    isVisible = true,
                    clientType = clientType,
                    engagementTitle = engagementTitle,
                    notes = prefillNotes,
                    attachedDiagnosticSummary = attachedDiagnosticSummary
                ),
                lastSubmittedInquiry = null
            )
        }
    }

    fun closeBookingSheet() {
        ephemeralState.update {
            it.copy(bookingDraft = it.bookingDraft.copy(isVisible = false, validationError = null))
        }
    }

    fun updateBookingDraft(transform: (BookingDraft) -> BookingDraft) {
        ephemeralState.update {
            it.copy(bookingDraft = transform(it.bookingDraft).copy(validationError = null))
        }
    }

    fun submitBooking() {
        val draft = ephemeralState.value.bookingDraft
        val trimmedName = draft.fullName.trim()
        val trimmedEmail = draft.email.trim()
        if (trimmedName.isEmpty()) {
            ephemeralState.update {
                it.copy(bookingDraft = draft.copy(validationError = "Please enter your full name."))
            }
            return
        }
        if (trimmedEmail.isEmpty() || !trimmedEmail.contains("@")) {
            ephemeralState.update {
                it.copy(bookingDraft = draft.copy(validationError = "Please enter a valid email address."))
            }
            return
        }

        val inquiry = ConsultationInquiry(
            id = UUID.randomUUID().toString(),
            createdAtMillis = System.currentTimeMillis(),
            clientType = draft.clientType,
            fullName = trimmedName,
            organizationOrRole = draft.organizationOrRole.trim().ifEmpty { "Not specified" },
            email = trimmedEmail,
            engagementTitle = draft.engagementTitle,
            notes = draft.notes.trim(),
            attachedDiagnosticSummary = draft.attachedDiagnosticSummary
        )

        viewModelScope.launch {
            store.saveInquiry(inquiry)
            ephemeralState.update {
                it.copy(
                    bookingDraft = BookingDraft(isVisible = false),
                    lastSubmittedInquiry = inquiry
                )
            }
        }
    }

    fun dismissSubmittedConfirmation() {
        ephemeralState.update { it.copy(lastSubmittedInquiry = null) }
    }

    fun setSavedInquiriesSheetVisible(visible: Boolean) {
        ephemeralState.update { it.copy(showSavedInquiriesSheet = visible) }
    }

    fun deleteInquiry(inquiryId: String) {
        viewModelScope.launch {
            store.deleteInquiry(inquiryId)
        }
    }

    fun buildDiagnosticSummaryText(state: KirithvikUiState): String {
        val weakest = state.diagnosticDimensions
            .filter { (state.diagnosticScores[it.id] ?: 0) < 2 }
        return buildString {
            appendLine("Kirithvik Consultancy — Startup QA Readiness Diagnostic")
            appendLine("Score: ${state.diagnosticScorePercent}% (${state.diagnosticTierLabel})")
            appendLine("Assessed Dimensions: ${state.diagnosticAnsweredCount}/${state.diagnosticDimensions.size}")
            appendLine()
            if (weakest.isNotEmpty()) {
                appendLine("Priority 30-60-90 Day Focus Areas:")
                weakest.forEach { dim ->
                    appendLine("- ${dim.title}: ${dim.remediation30}")
                }
            } else {
                appendLine("All assessed dimensions meet Shift-Left Ready benchmarks.")
            }
        }.trim()
    }

    fun buildInquiryBriefText(inquiry: ConsultationInquiry): String = buildString {
        appendLine("Kirithvik Consultancy — Engagement Request")
        appendLine("Engagement Model: ${inquiry.engagementTitle}")
        appendLine("Client Profile: ${inquiry.clientType.label}")
        appendLine("Name: ${inquiry.fullName}")
        appendLine("Organization / Role: ${inquiry.organizationOrRole}")
        appendLine("Email: ${inquiry.email}")
        if (inquiry.notes.isNotBlank()) {
            appendLine("Scope / Stack Notes: ${inquiry.notes}")
        }
        if (inquiry.attachedDiagnosticSummary.isNotBlank()) {
            appendLine()
            appendLine(inquiry.attachedDiagnosticSummary)
        }
    }.trim()
}
