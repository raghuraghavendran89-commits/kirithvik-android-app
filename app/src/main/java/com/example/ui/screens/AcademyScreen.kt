package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.model.CareerOffering
import com.example.model.ClientType
import com.example.model.EngagementOffer
import com.example.model.TrainingTrack
import com.example.ui.components.EngagementOfferCard
import com.example.ui.components.SectionHeader
import com.example.ui.theme.LocalKirithvikColors
import com.example.viewmodel.AcademySubTab
import com.example.viewmodel.KirithvikUiState

@Composable
fun AcademyScreen(
    uiState: KirithvikUiState,
    onSelectSubTab: (AcademySubTab) -> Unit,
    onToggleModule: (String) -> Unit,
    onRequestBootcamp: () -> Unit,
    onRequestCareerOffer: (EngagementOffer) -> Unit,
    onBookCareerGuidance: (CareerOffering) -> Unit,
    modifier: Modifier = Modifier
) {
    val graduateOffers = uiState.engagementOffers.filter {
        it.id == "offer_launchpad" || it.id == "offer_bootcamp"
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column(modifier = Modifier.widthIn(max = 760.dp)) {
                SectionHeader(
                    eyebrow = "IT Graduate Career & QA Training",
                    title = "Production-Ready SDET Mentorship",
                    subtitle = "Built for CS/IT graduates, freshers entering automation, and manual QA engineers transitioning into SDET roles."
                )
                Spacer(modifier = Modifier.height(12.dp))
                SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                    AcademySubTab.entries.forEachIndexed { index, tab ->
                        SegmentedButton(
                            shape = SegmentedButtonDefaults.itemShape(
                                index = index,
                                count = AcademySubTab.entries.size
                            ),
                            selected = uiState.academySubTab == tab,
                            onClick = { onSelectSubTab(tab) },
                            modifier = Modifier.testTag("academy_tab_${tab.name.lowercase()}")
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

        if (uiState.academySubTab == AcademySubTab.TRACKS) {
            item {
                Column(modifier = Modifier.widthIn(max = 760.dp)) {
                    TrainingProgressBanner(
                        completedCount = uiState.completedTrainingCount,
                        totalCount = uiState.totalTrainingModules
                    )
                }
            }

            items(uiState.trainingTracks, key = { it.code }) { track ->
                Box(modifier = Modifier.widthIn(max = 760.dp)) {
                    TrainingTrackCard(
                        track = track,
                        completedModuleIds = uiState.completedModuleIds,
                        onToggleModule = onToggleModule
                    )
                }
            }

            item {
                Column(modifier = Modifier.widthIn(max = 760.dp)) {
                    Button(
                        onClick = onRequestBootcamp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("academy_enroll_bootcamp_button"),
                        shape = MaterialTheme.shapes.small
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.School,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Apply for 6–8 Week Hands-On SDET Bootcamp",
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
            }
        } else {
            items(uiState.careerOfferings, key = { it.id }) { offering ->
                Box(modifier = Modifier.widthIn(max = 760.dp)) {
                    CareerOfferingCard(
                        offering = offering,
                        onBookGuidance = { onBookCareerGuidance(offering) }
                    )
                }
            }

            item {
                Column(
                    modifier = Modifier
                        .widthIn(max = 760.dp)
                        .padding(top = 6.dp)
                ) {
                    SectionHeader(
                        eyebrow = "Packaged Programs",
                        title = "Graduate Launchpad & Bootcamp"
                    )
                }
            }

            items(graduateOffers, key = { it.id }) { offer ->
                Box(modifier = Modifier.widthIn(max = 760.dp)) {
                    EngagementOfferCard(
                        offer = offer,
                        onRequestClick = onRequestCareerOffer
                    )
                }
            }
        }
    }
}

@Composable
private fun TrainingProgressBanner(
    completedCount: Int,
    totalCount: Int
) {
    val ext = LocalKirithvikColors.current
    val progress = if (totalCount == 0) 0f else completedCount.toFloat() / totalCount.toFloat()
    val percent = (progress * 100).toInt()
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        ),
        border = BorderStroke(1.dp, ext.cardBorder)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "YOUR SDET SYLLABUS READINESS",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "$completedCount / $totalCount modules ($percent%)",
                    style = MaterialTheme.typography.labelMedium,
                    color = ext.signalPass
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(MaterialTheme.shapes.small),
                color = ext.signalPass,
                trackColor = MaterialTheme.colorScheme.surfaceVariant,
                strokeCap = StrokeCap.Round
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Tap any topic below to track skills you have mastered across Tracks A–D.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun TrainingTrackCard(
    track: TrainingTrack,
    completedModuleIds: Set<String>,
    onToggleModule: (String) -> Unit
) {
    val ext = LocalKirithvikColors.current
    val trackDone = track.modules.count { it.id in completedModuleIds }
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, ext.cardBorder)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = MaterialTheme.shapes.extraSmall,
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text(
                        text = track.code,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
                Text(
                    text = "$trackDone/${track.modules.size} completed",
                    style = MaterialTheme.typography.labelMedium,
                    color = if (trackDone == track.modules.size) ext.signalPass else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = track.title,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = track.focusSummary,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(10.dp))
            HorizontalDivider(color = ext.cardBorder)
            Spacer(modifier = Modifier.height(6.dp))
            track.modules.forEach { module ->
                val checked = module.id in completedModuleIds
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(MaterialTheme.shapes.small)
                        .testTag("training_module_${module.id}")
                        .clickable { onToggleModule(module.id) }
                        .padding(vertical = 10.dp, horizontal = 4.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(
                        imageVector = if (checked) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                        contentDescription = if (checked) "Completed" else "Not completed",
                        tint = if (checked) ext.signalPass else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier
                            .padding(top = 2.dp)
                            .size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = module.title,
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = module.detail,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CareerOfferingCard(
    offering: CareerOffering,
    onBookGuidance: () -> Unit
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
                text = offering.title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = offering.subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(10.dp))
            offering.deliverables.forEach { deliverable ->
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
                        text = deliverable,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            Button(
                onClick = onBookGuidance,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("career_book_${offering.id}"),
                shape = MaterialTheme.shapes.small,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.secondary,
                    contentColor = Color.White
                )
            ) {
                Text(
                    text = "Request 1-on-1 Session",
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }
}
