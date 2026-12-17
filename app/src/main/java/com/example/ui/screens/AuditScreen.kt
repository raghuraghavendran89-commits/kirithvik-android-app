package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoFixHigh
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.model.AuditPhase
import com.example.model.ClientType
import com.example.model.DiagnosticDimension
import com.example.model.TestingPyramidLayer
import com.example.ui.components.SectionHeader
import com.example.ui.components.TechBadgeChip
import com.example.ui.components.sharePlainText
import com.example.ui.theme.LocalKirithvikColors
import com.example.viewmodel.AuditSubTab
import com.example.viewmodel.KirithvikUiState

@Composable
fun AuditScreen(
    uiState: KirithvikUiState,
    onSelectSubTab: (AuditSubTab) -> Unit,
    onSelectPyramidTier: (Int) -> Unit,
    onSetDiagnosticAnswer: (String, Int) -> Unit,
    onResetDiagnostic: () -> Unit,
    onBookAuditWithSummary: (String) -> Unit,
    buildDiagnosticSummary: (KirithvikUiState) -> String,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column(modifier = Modifier.widthIn(max = 760.dp)) {
                SectionHeader(
                    eyebrow = "Startup QA Audit & Lean Testing",
                    title = "Shift-Left Stability Without Slowing Sprints",
                    subtitle = "Explore our 2-week fixed audit blueprint or score your team's current QA maturity."
                )
                Spacer(modifier = Modifier.height(12.dp))
                SingleChoiceSegmentedButtonRow(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    AuditSubTab.entries.forEachIndexed { index, tab ->
                        SegmentedButton(
                            shape = SegmentedButtonDefaults.itemShape(
                                index = index,
                                count = AuditSubTab.entries.size
                            ),
                            selected = uiState.auditSubTab == tab,
                            onClick = { onSelectSubTab(tab) },
                            modifier = Modifier.testTag("audit_tab_${tab.name.lowercase()}")
                        ) {
                            Text(
                                text = tab.label,
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                    }
                }
            }
        }

        if (uiState.auditSubTab == AuditSubTab.BLUEPRINT) {
            item {
                Column(modifier = Modifier.widthIn(max = 760.dp)) {
                    WhyStartupsStruggleCard()
                }
            }

            item {
                Column(modifier = Modifier.widthIn(max = 760.dp)) {
                    SectionHeader(
                        eyebrow = "2-Week Fixed Engagement",
                        title = "3-Phase Startup QA Audit"
                    )
                }
            }

            items(uiState.auditPhases, key = { it.phaseNumber }) { phase ->
                Box(modifier = Modifier.widthIn(max = 760.dp)) {
                    AuditPhaseCard(phase = phase)
                }
            }

            item {
                Column(modifier = Modifier.widthIn(max = 760.dp)) {
                    SectionHeader(
                        eyebrow = "Startup Testing Pyramid",
                        title = "Tap a Layer to Inspect Best Practices",
                        subtitle = "Designed to prevent brittle UI test bloat while guarding critical revenue journeys."
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    InteractiveTestingPyramid(
                        layers = uiState.testingPyramid,
                        selectedTier = uiState.selectedPyramidTier,
                        onSelectTier = onSelectPyramidTier
                    )
                }
            }

            item {
                Column(modifier = Modifier.widthIn(max = 760.dp)) {
                    Button(
                        onClick = { onSelectSubTab(AuditSubTab.DIAGNOSTIC) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("audit_launch_diagnostic_button"),
                        shape = MaterialTheme.shapes.small
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.AutoFixHigh,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Run Interactive QA Readiness Diagnostic",
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
            }
        } else {
            item {
                Column(modifier = Modifier.widthIn(max = 760.dp)) {
                    DiagnosticScoreHeaderCard(
                        uiState = uiState,
                        onReset = onResetDiagnostic,
                        onShare = {
                            sharePlainText(
                                context = context,
                                subject = "Kirithvik Startup QA Readiness Diagnostic",
                                body = buildDiagnosticSummary(uiState)
                            )
                        }
                    )
                }
            }

            items(uiState.diagnosticDimensions, key = { it.id }) { dimension ->
                Box(modifier = Modifier.widthIn(max = 760.dp)) {
                    DiagnosticDimensionCard(
                        dimension = dimension,
                        selectedScore = uiState.diagnosticScores[dimension.id],
                        onSelectScore = { score -> onSetDiagnosticAnswer(dimension.id, score) }
                    )
                }
            }

            item {
                Column(modifier = Modifier.widthIn(max = 760.dp)) {
                    RoadmapPreviewCard(
                        uiState = uiState,
                        onBookAudit = {
                            onBookAuditWithSummary(buildDiagnosticSummary(uiState))
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun WhyStartupsStruggleCard() {
    val ext = LocalKirithvikColors.current
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        ),
        border = BorderStroke(1.dp, ext.cardBorder)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "THE STARTUP QA DILEMMA",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Shipping fast with zero automated testing creates compounding technical debt and production regressions—while heavy enterprise manual QA paralyzes sprint velocity.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun AuditPhaseCard(phase: AuditPhase) {
    val ext = LocalKirithvikColors.current
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, ext.cardBorder)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    shape = MaterialTheme.shapes.small,
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text(
                        text = phase.dayRange,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "Phase ${phase.phaseNumber}: ${phase.title}",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = phase.description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(10.dp))
            phase.focusAreas.forEach { area ->
                Row(
                    modifier = Modifier.padding(vertical = 3.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = null,
                        tint = ext.signalPass,
                        modifier = Modifier
                            .padding(top = 2.dp)
                            .size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = area,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun InteractiveTestingPyramid(
    layers: List<TestingPyramidLayer>,
    selectedTier: Int,
    onSelectTier: (Int) -> Unit
) {
    val ext = LocalKirithvikColors.current
    // Display top-down: Tier 4 (AI Acceleration) -> Tier 3 (CI/CD Gates) -> Tier 2 (UI Smoke) -> Tier 1 (API First)
    val visualOrder = layers.sortedByDescending { it.tier }
    val selectedLayer = layers.firstOrNull { it.tier == selectedTier } ?: layers.first()

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        visualOrder.forEach { layer ->
            val widthFraction = when (layer.tier) {
                4 -> 0.62f
                3 -> 0.75f
                2 -> 0.88f
                else -> 1.0f
            }
            val isSelected = layer.tier == selectedTier
            Surface(
                modifier = Modifier
                    .fillMaxWidth(widthFraction)
                    .testTag("pyramid_tier_${layer.tier}")
                    .clickable { onSelectTier(layer.tier) },
                shape = MaterialTheme.shapes.small,
                color = if (isSelected) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.surface
                },
                border = BorderStroke(
                    width = if (isSelected) 1.5.dp else 1.dp,
                    color = if (isSelected) MaterialTheme.colorScheme.primary else ext.cardBorder
                )
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "LAYER ${layer.tier}",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (isSelected) {
                            MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f)
                        } else {
                            MaterialTheme.colorScheme.primary
                        }
                    )
                    Text(
                        text = layer.title,
                        style = MaterialTheme.typography.titleSmall,
                        color = if (isSelected) {
                            MaterialTheme.colorScheme.onPrimary
                        } else {
                            MaterialTheme.colorScheme.onSurface
                        },
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.medium,
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceContainerLow
            ),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.4f))
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = selectedLayer.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = selectedLayer.subtitle,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = selectedLayer.guidance,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(10.dp))
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    selectedLayer.tools.forEach { tool ->
                        TechBadgeChip(label = tool)
                    }
                }
            }
        }
    }
}

@Composable
private fun DiagnosticScoreHeaderCard(
    uiState: KirithvikUiState,
    onReset: () -> Unit,
    onShare: () -> Unit
) {
    val ext = LocalKirithvikColors.current
    val animatedProgress by animateFloatAsState(
        targetValue = uiState.diagnosticScorePercent / 100f,
        animationSpec = tween(durationMillis = 450),
        label = "diagnosticGauge"
    )
    val scoreColor = when {
        uiState.diagnosticAnsweredCount == 0 -> MaterialTheme.colorScheme.primary
        uiState.diagnosticScorePercent < 40 -> ext.signalRisk
        uiState.diagnosticScorePercent < 75 -> ext.signalWarn
        else -> ext.signalPass
    }
    val trackColor = MaterialTheme.colorScheme.surfaceVariant

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, ext.cardBorder)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(86.dp),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val stroke = 9.dp.toPx()
                    val diameter = size.minDimension - stroke
                    val topLeft = Offset(stroke / 2f, stroke / 2f)
                    drawArc(
                        color = trackColor,
                        startAngle = 135f,
                        sweepAngle = 270f,
                        useCenter = false,
                        topLeft = topLeft,
                        size = Size(diameter, diameter),
                        style = Stroke(width = stroke, cap = StrokeCap.Round)
                    )
                    drawArc(
                        color = scoreColor,
                        startAngle = 135f,
                        sweepAngle = 270f * animatedProgress,
                        useCenter = false,
                        topLeft = topLeft,
                        size = Size(diameter, diameter),
                        style = Stroke(width = stroke, cap = StrokeCap.Round)
                    )
                }
                Text(
                    text = "${uiState.diagnosticScorePercent}%",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = uiState.diagnosticTierLabel,
                    style = MaterialTheme.typography.titleMedium,
                    color = scoreColor
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "${uiState.diagnosticAnsweredCount} of ${uiState.diagnosticDimensions.size} dimensions scored",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Score each dimension below to generate your tailored 30-60-90 day plan.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Column {
                IconButton(
                    onClick = onShare,
                    modifier = Modifier.testTag("diagnostic_share_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Share,
                        contentDescription = "Share diagnostic report",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
                IconButton(
                    onClick = onReset,
                    modifier = Modifier.testTag("diagnostic_reset_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Refresh,
                        contentDescription = "Reset diagnostic scores",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
private fun DiagnosticDimensionCard(
    dimension: DiagnosticDimension,
    selectedScore: Int?,
    onSelectScore: (Int) -> Unit
) {
    val ext = LocalKirithvikColors.current
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, ext.cardBorder)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = dimension.area.uppercase(),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = dimension.title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = dimension.prompt,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(10.dp))
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                dimension.options.forEach { option ->
                    val isSelected = selectedScore == option.score
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("diag_${dimension.id}_opt_${option.score}")
                            .clickable { onSelectScore(option.score) },
                        shape = MaterialTheme.shapes.small,
                        color = if (isSelected) {
                            MaterialTheme.colorScheme.primaryContainer
                        } else {
                            MaterialTheme.colorScheme.surfaceContainerLow
                        },
                        border = BorderStroke(
                            width = if (isSelected) 1.5.dp else 1.dp,
                            color = if (isSelected) MaterialTheme.colorScheme.primary else ext.cardBorder
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = option.label,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = if (isSelected) {
                                        MaterialTheme.colorScheme.onPrimaryContainer
                                    } else {
                                        MaterialTheme.colorScheme.onSurface
                                    }
                                )
                                Text(
                                    text = option.detail,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = if (isSelected) {
                                        MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                                    } else {
                                        MaterialTheme.colorScheme.onSurfaceVariant
                                    }
                                )
                            }
                            if (isSelected) {
                                Spacer(modifier = Modifier.width(8.dp))
                                Icon(
                                    imageVector = Icons.Rounded.CheckCircle,
                                    contentDescription = "Selected",
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun RoadmapPreviewCard(
    uiState: KirithvikUiState,
    onBookAudit: () -> Unit
) {
    val ext = LocalKirithvikColors.current
    val gaps = uiState.diagnosticDimensions.filter {
        (uiState.diagnosticScores[it.id] ?: 0) < 2
    }
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.45f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "GENERATED 30-60-90 DAY FOCUS",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = if (gaps.isEmpty()) {
                    "Shift-Left Benchmark Met"
                } else {
                    "${gaps.size} Priority Transformation Areas"
                },
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(8.dp))
            if (gaps.isEmpty()) {
                Text(
                    text = "Your scored dimensions align with Shift-Left Ready engineering standards. Consider an Automation Starter Sprint or AI QE expansion.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            } else {
                gaps.take(3).forEachIndexed { idx, dim ->
                    val phaseLabel = when (idx) {
                        0 -> "Days 1–30"
                        1 -> "Days 31–60"
                        else -> "Days 61–90"
                    }
                    val action = when (idx) {
                        0 -> dim.remediation30
                        1 -> dim.remediation60
                        else -> dim.remediation90
                    }
                    Column(modifier = Modifier.padding(vertical = 4.dp)) {
                        Text(
                            text = "$phaseLabel · ${dim.title}",
                            style = MaterialTheme.typography.labelLarge,
                            color = ext.signalPass
                        )
                        Text(
                            text = action,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(14.dp))
            Button(
                onClick = onBookAudit,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("diagnostic_book_audit_button"),
                shape = MaterialTheme.shapes.small,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = Color.White
                )
            ) {
                Text(
                    text = "Book 2-Week Audit With This Score",
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }
}
