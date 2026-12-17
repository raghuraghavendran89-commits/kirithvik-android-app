package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Architecture
import androidx.compose.material.icons.rounded.AutoGraph
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.model.ClientType
import com.example.model.EngagementOffer
import com.example.ui.components.ArchitecturalHeroSurface
import com.example.ui.components.EngagementOfferCard
import com.example.ui.components.KirithvikEmblem
import com.example.ui.components.SectionHeader
import com.example.ui.components.TechBadgeChip
import com.example.ui.theme.LocalKirithvikColors
import com.example.viewmodel.KirithvikUiState

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun OverviewScreen(
    uiState: KirithvikUiState,
    onNavigateToServices: () -> Unit,
    onNavigateToAudit: () -> Unit,
    onNavigateToAcademy: () -> Unit,
    onRequestOffer: (EngagementOffer) -> Unit,
    onOpenBookConsultation: () -> Unit,
    modifier: Modifier = Modifier
) {
    val ext = LocalKirithvikColors.current
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        item {
            Column(modifier = Modifier.widthIn(max = 760.dp)) {
                ArchitecturalHeroSurface {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            KirithvikEmblem(size = 42.dp)
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = "KIRITHVIK CONSULTANCY",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = ext.signalPass
                                )
                                Text(
                                    text = "Enterprise QE & Talent Enablement",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = ext.heroOnSurface
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "Release Confidence Without Bloated QA Overhead",
                            style = MaterialTheme.typography.headlineLarge,
                            color = ext.heroOnSurface
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Bridging velocity and software reliability for startups and enterprises—while equipping IT graduates and manual testers with production-ready SDET automation skills.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = ext.heroMuted
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Button(
                                onClick = onOpenBookConsultation,
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("hero_book_consultation_button"),
                                shape = MaterialTheme.shapes.small,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = ext.signalPass,
                                    contentColor = Color.White
                                )
                            ) {
                                Text(
                                    text = "Book Strategy Call",
                                    style = MaterialTheme.typography.labelLarge
                                )
                            }
                            OutlinedButton(
                                onClick = onNavigateToAudit,
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("hero_startup_audit_button"),
                                shape = MaterialTheme.shapes.small,
                                border = BorderStroke(1.dp, ext.heroOnSurface.copy(alpha = 0.4f)),
                                colors = ButtonDefaults.outlinedButtonColors(
                                    contentColor = ext.heroOnSurface
                                )
                            ) {
                                Text(
                                    text = "QA Diagnostic",
                                    style = MaterialTheme.typography.labelLarge
                                )
                            }
                        }
                    }
                }
            }
        }

        // Leadership Anchor Strip
        item {
            Column(modifier = Modifier.widthIn(max = 760.dp)) {
                SectionHeader(
                    eyebrow = "Leadership Anchor",
                    title = "15+ Years Enterprise SDET Authority",
                    subtitle = "Battle-tested across mission-critical banking, payments, and healthcare ecosystems."
                )
                Spacer(modifier = Modifier.height(10.dp))
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    uiState.leadershipCredentials.forEach { credential ->
                        TechBadgeChip(
                            label = credential,
                            containerColor = MaterialTheme.colorScheme.surface,
                            contentColor = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }

        // Fast-Access Track Cards
        item {
            Column(modifier = Modifier.widthIn(max = 760.dp)) {
                SectionHeader(
                    eyebrow = "Two Core Audiences",
                    title = "Choose Your Blueprint Track"
                )
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    TrackShortcutCard(
                        icon = Icons.Rounded.Speed,
                        eyebrow = "STARTUPS & TEAMS",
                        title = "2-Week QA Audit",
                        body = "3-phase audit, failure matrix & 30-60-90 day roadmap.",
                        ctaLabel = "Run Diagnostic",
                        onClick = onNavigateToAudit,
                        accent = MaterialTheme.colorScheme.primary,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("overview_audit_shortcut")
                    )
                    TrackShortcutCard(
                        icon = Icons.Rounded.School,
                        eyebrow = "IT GRADUATES & QAs",
                        title = "SDET Launchpad",
                        body = "Tracks A–D, GitHub portfolio & 3 mock interviews.",
                        ctaLabel = "View Syllabus",
                        onClick = onNavigateToAcademy,
                        accent = ext.signalPass,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("overview_academy_shortcut")
                    )
                }
            }
        }

        // 8 Service Tracks Preview Card
        item {
            Column(modifier = Modifier.widthIn(max = 760.dp)) {
                Card(
                    onClick = onNavigateToServices,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("overview_services_card"),
                    shape = MaterialTheme.shapes.medium,
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                    ),
                    border = BorderStroke(1.dp, ext.cardBorder)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = MaterialTheme.shapes.small,
                            color = MaterialTheme.colorScheme.primaryContainer
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Architecture,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier
                                    .padding(12.dp)
                                    .size(24.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "8 Core Practice Pillars",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "QA Audits, Fractional Strategy, AI/LLM Automation, Enterprise Frameworks, CI/CD, Banking QA, Talent & Training",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = "Explore all 8 service tracks",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }

        // Productized Engagement Models
        item {
            Column(modifier = Modifier.widthIn(max = 760.dp)) {
                SectionHeader(
                    eyebrow = "Engagement Packaging",
                    title = "Productized Engagement Models",
                    subtitle = "Fixed-scope audits, sprint accelerators, and structured mentorship packages."
                )
            }
        }

        item {
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(uiState.engagementOffers, key = { it.id }) { offer ->
                    EngagementOfferCard(
                        offer = offer,
                        onRequestClick = onRequestOffer,
                        modifier = Modifier.width(310.dp)
                    )
                }
            }
        }

        // Practitioner-Led Credibility Positioning
        item {
            Column(modifier = Modifier.widthIn(max = 760.dp)) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.medium,
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    border = BorderStroke(1.dp, ext.cardBorder)
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Rounded.Verified,
                                contentDescription = null,
                                tint = ext.signalPass,
                                modifier = Modifier.size(22.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Practitioner-Led Execution",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Unlike generic consultancies or academic bootcamps, every engagement at Kirithvik Consultancy is designed, reviewed, and overseen by enterprise test architects who have built and scaled automation inside mission-critical banking and transactional environments.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                            ValuePillarStat(
                                icon = Icons.Rounded.Security,
                                label = "Banking & Payments Grade",
                                modifier = Modifier.weight(1f)
                            )
                            ValuePillarStat(
                                icon = Icons.Rounded.AutoGraph,
                                label = "Shift-Left Sprint Velocity",
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun TrackShortcutCard(
    icon: ImageVector,
    eyebrow: String,
    title: String,
    body: String,
    ctaLabel: String,
    onClick: () -> Unit,
    accent: Color,
    modifier: Modifier = Modifier
) {
    val ext = LocalKirithvikColors.current
    Card(
        onClick = onClick,
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, ext.cardBorder)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = accent,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = eyebrow,
                style = MaterialTheme.typography.labelSmall,
                color = accent
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = body,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(10.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = ctaLabel,
                    style = MaterialTheme.typography.labelLarge,
                    color = accent
                )
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDescription = null,
                    tint = accent,
                    modifier = Modifier.size(14.dp)
                )
            }
        }
    }
}

@Composable
private fun ValuePillarStat(
    icon: ImageVector,
    label: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(18.dp)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}
