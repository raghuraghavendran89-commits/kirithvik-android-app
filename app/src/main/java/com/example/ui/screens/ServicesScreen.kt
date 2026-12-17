package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.model.ClientType
import com.example.model.EngagementOffer
import com.example.model.PillarCategory
import com.example.model.PracticePillar
import com.example.ui.components.EngagementOfferCard
import com.example.ui.components.SectionHeader
import com.example.ui.components.TechBadgeChip
import com.example.ui.theme.LocalKirithvikColors
import com.example.viewmodel.KirithvikUiState

@Composable
fun ServicesScreen(
    uiState: KirithvikUiState,
    onSelectCategory: (PillarCategory) -> Unit,
    onTogglePillarExpanded: (Int) -> Unit,
    onInquirePillar: (PracticePillar) -> Unit,
    onRequestOffer: (EngagementOffer) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Column(modifier = Modifier.widthIn(max = 760.dp)) {
                SectionHeader(
                    eyebrow = "Core Practice Pillars",
                    title = "8 Specialized QE & Talent Tracks",
                    subtitle = "Tap any pillar to inspect architectural deliverables, tooling stack, and recommended engagement model."
                )
            }
        }

        item {
            LazyRow(
                modifier = Modifier.widthIn(max = 760.dp).fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(PillarCategory.entries) { category ->
                    val selected = category == uiState.selectedPillarCategory
                    FilterChip(
                        selected = selected,
                        onClick = { onSelectCategory(category) },
                        modifier = Modifier.testTag("filter_category_${category.name.lowercase()}"),
                        label = {
                            Text(
                                text = category.label,
                                style = MaterialTheme.typography.labelLarge
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                        )
                    )
                }
            }
        }

        items(uiState.filteredPillars, key = { it.number }) { pillar ->
            Box(modifier = Modifier.widthIn(max = 760.dp)) {
                PillarExpandableCard(
                    pillar = pillar,
                    isExpanded = uiState.expandedPillarNumber == pillar.number,
                    onToggleExpand = { onTogglePillarExpanded(pillar.number) },
                    onInquire = { onInquirePillar(pillar) }
                )
            }
        }

        item {
            Column(
                modifier = Modifier
                    .widthIn(max = 760.dp)
                    .padding(top = 10.dp)
            ) {
                SectionHeader(
                    eyebrow = "Engagement Models",
                    title = "Compare All 5 Packaged Offers",
                    subtitle = "Structured for Seed-to-Series B startups, enterprises, and aspiring SDETs."
                )
            }
        }

        items(uiState.engagementOffers, key = { it.id }) { offer ->
            Box(modifier = Modifier.widthIn(max = 760.dp)) {
                EngagementOfferCard(
                    offer = offer,
                    onRequestClick = onRequestOffer
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun PillarExpandableCard(
    pillar: PracticePillar,
    isExpanded: Boolean,
    onToggleExpand: () -> Unit,
    onInquire: () -> Unit
) {
    val ext = LocalKirithvikColors.current
    Card(
        onClick = onToggleExpand,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("pillar_card_${pillar.number}"),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(
            width = if (isExpanded) 1.5.dp else 1.dp,
            color = if (isExpanded) MaterialTheme.colorScheme.primary else ext.cardBorder
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = MaterialTheme.shapes.small,
                    color = if (isExpanded) {
                        MaterialTheme.colorScheme.primary
                    } else {
                        MaterialTheme.colorScheme.primaryContainer
                    }
                ) {
                    Text(
                        text = "0${pillar.number}",
                        style = MaterialTheme.typography.labelMedium,
                        color = if (isExpanded) {
                            MaterialTheme.colorScheme.onPrimary
                        } else {
                            MaterialTheme.colorScheme.onPrimaryContainer
                        },
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = pillar.category.label.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = pillar.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                Icon(
                    imageVector = if (isExpanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                    contentDescription = if (isExpanded) "Collapse pillar" else "Expand pillar",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = pillar.summary,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            AnimatedVisibility(
                visible = isExpanded,
                enter = expandVertically(),
                exit = shrinkVertically()
            ) {
                Column(modifier = Modifier.padding(top = 12.dp)) {
                    HorizontalDivider(color = ext.cardBorder)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "KEY ARCHITECTURAL DELIVERABLES",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    pillar.highlights.forEach { item ->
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
                                text = item,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "TOOLING & STACK",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        pillar.techStack.forEach { tool ->
                            TechBadgeChip(label = tool)
                        }
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                    OutlinedButton(
                        onClick = onInquire,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("inquire_pillar_${pillar.number}"),
                        shape = MaterialTheme.shapes.small
                    ) {
                        Text(
                            text = "Inquire: ${pillar.recommendedOffer}",
                            style = MaterialTheme.typography.labelLarge
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }
    }
}
