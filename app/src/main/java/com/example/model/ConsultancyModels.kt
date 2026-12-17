package com.example.model

enum class PillarCategory(val label: String) {
    ALL("All 8 Tracks"),
    AUDIT_STRATEGY("Audit & Strategy"),
    AUTOMATION_AI("Automation & AI"),
    ENTERPRISE_CICD("Enterprise & CI/CD"),
    TALENT_TRAINING("Talent & Training")
}

data class PracticePillar(
    val number: Int,
    val title: String,
    val category: PillarCategory,
    val summary: String,
    val highlights: List<String>,
    val techStack: List<String>,
    val recommendedOffer: String
)

data class EngagementOffer(
    val id: String,
    val name: String,
    val targetAudience: String,
    val duration: String,
    val deliverables: List<String>,
    val accentTag: String
)

data class AuditPhase(
    val phaseNumber: Int,
    val dayRange: String,
    val title: String,
    val description: String,
    val focusAreas: List<String>
)

data class TestingPyramidLayer(
    val tier: Int,
    val title: String,
    val subtitle: String,
    val tools: List<String>,
    val guidance: String
)

data class DiagnosticOption(
    val score: Int,
    val label: String,
    val detail: String
)

data class DiagnosticDimension(
    val id: String,
    val title: String,
    val area: String,
    val prompt: String,
    val options: List<DiagnosticOption>,
    val remediation30: String,
    val remediation60: String,
    val remediation90: String
)

data class CareerOffering(
    val id: String,
    val title: String,
    val subtitle: String,
    val deliverables: List<String>
)

data class TrainingModule(
    val id: String,
    val title: String,
    val detail: String
)

data class TrainingTrack(
    val code: String,
    val title: String,
    val focusSummary: String,
    val modules: List<TrainingModule>
)

enum class ClientType(val label: String) {
    STARTUP("Startup / Growth Team"),
    ENTERPRISE("Enterprise Engineering"),
    GRADUATE("IT Graduate / Manual QA")
}

data class ConsultationInquiry(
    val id: String,
    val createdAtMillis: Long,
    val clientType: ClientType,
    val fullName: String,
    val organizationOrRole: String,
    val email: String,
    val engagementTitle: String,
    val notes: String,
    val attachedDiagnosticSummary: String = ""
)
