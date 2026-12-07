package com.brajesh.gaas.ui

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DateRange
import androidx.compose.material.icons.automirrored.outlined.List
import androidx.compose.material.icons.outlined.Warning
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.brajesh.gaas.data.DaySummary
import com.brajesh.gaas.data.MacroGoal
import com.brajesh.gaas.data.MealEntry
import com.brajesh.gaas.repository.DaySlice
import com.brajesh.gaas.ui.theme.macroColors
import kotlin.math.roundToInt

/**
 * History: weekly chart up top, then every logged day (newest first) as a row
 * showing that day's calories vs goal. Tapping a day opens its meal list.
 */
@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun HistoryScreen(
    days: List<DaySummary>,
    goal: MacroGoal?,
    weekly: List<DaySlice>,
    onDayClick: (String) -> Unit,
    onNavigate: (BottomTab) -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("History") },
                navigationIcon = { BackArrow(onBack) }
            )
        },
        bottomBar = { GaaSBottomBar(BottomTab.HISTORY, onNavigate) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item { Spacer(Modifier.height(4.dp)) }
            item { WeeklyChart(slices = weekly, goal = goal) }
            item { SectionHeader("Past days") }
            if (days.isEmpty()) {
                item {
                    EmptyState(
                        text = "Nothing logged yet — days will show up here as you track meals.",
                        icon = Icons.Outlined.DateRange
                    )
                }
            }
            items(days, key = { it.dayKey }) { summary ->
                DayRow(
                    summary = summary,
                    goal = goal,
                    onClick = { onDayClick(summary.dayKey) },
                    modifier = Modifier.animateItemPlacement()
                )
            }
            item { Spacer(Modifier.height(80.dp)) }
        }
    }
}

@Composable
private fun DayRow(
    summary: DaySummary,
    goal: MacroGoal?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val hasGoal = goal != null && goal.calories > 0
    val goalCal = goal?.calories ?: 0.0
    val over = hasGoal && summary.calories > goalCal
    val fraction = if (hasGoal) (summary.calories / goalCal).coerceIn(0.0, 1.0).toFloat() else 0f
    val macroColors = MaterialTheme.macroColors

    GaaSCard(onClick = onClick, modifier = modifier) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(formatDayLabel(summary.dayKey), style = MaterialTheme.typography.titleMedium)
                    formatRelativeDay(summary.dayKey).takeIf { it.isNotBlank() }?.let { relative ->
                        Text(
                            relative,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.outline
                        )
                    }
                }
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = if (over) MaterialTheme.colorScheme.errorContainer
                    else MaterialTheme.colorScheme.primaryContainer,
                    contentColor = if (over) MaterialTheme.colorScheme.onErrorContainer
                    else MaterialTheme.colorScheme.onPrimaryContainer
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    ) {
                        if (over) {
                            Icon(
                                imageVector = Icons.Outlined.Warning,
                                contentDescription = null,
                                modifier = Modifier.padding(end = 4.dp).height(14.dp)
                            )
                        }
                        Text(
                            text = if (hasGoal) {
                                "${summary.calories.roundToInt()} / ${goalCal.roundToInt()} kcal"
                            } else {
                                "${summary.calories.roundToInt()} kcal"
                            },
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
            }
            Text(
                text = when {
                    over -> "Over goal by ${(summary.calories - goalCal).roundToInt()} kcal"
                    hasGoal -> "${(goalCal - summary.calories).roundToInt()} kcal left"
                    else -> "No goal set"
                },
                style = MaterialTheme.typography.bodySmall,
                color = if (over) macroColors.overGoal else MaterialTheme.colorScheme.outline
            )
            if (hasGoal) {
                LinearProgressIndicator(
                    progress = { fraction },
                    color = if (over) macroColors.overGoal else macroColors.calories,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            Text(
                "P ${summary.proteinG.roundToInt()}g · C ${summary.carbsG.roundToInt()}g · F ${summary.fatG.roundToInt()}g",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.outline
            )
    }
}

/** Read-only view of one day's meals, reached from the history list. */
@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun DayDetailScreen(
    dayKey: String,
    goal: MacroGoal?,
    meals: List<MealEntry>,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(formatLongDayLabel(dayKey), maxLines = 1) },
                navigationIcon = { BackArrow(onBack) }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item { Spacer(Modifier.height(4.dp)) }
            item { DayTotalsCard(goal = goal, meals = meals) }
            item { SectionHeader("Meals") }
            if (meals.isEmpty()) {
                item {
                    EmptyState("No meals logged this day.", icon = Icons.AutoMirrored.Outlined.List)
                }
            }
            items(meals, key = { it.id }) { meal ->
                MealRow(meal, modifier = Modifier.animateItemPlacement())
            }
            item { Spacer(Modifier.height(80.dp)) }
        }
    }
}

@Composable
private fun DayTotalsCard(goal: MacroGoal?, meals: List<MealEntry>) {
    val consumedCalories = meals.sumOf { it.calories }
    val consumedProteinG = meals.sumOf { it.proteinG }
    val consumedCarbsG = meals.sumOf { it.carbsG }
    val consumedFatG = meals.sumOf { it.fatG }

    GaaSCard {
            if (goal == null) {
                Text(
                    "No goal set for this day.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            } else {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    MacroRing("Calories", consumedCalories, goal.calories, "kcal", Modifier.weight(1f))
                    MacroRing("Protein", consumedProteinG, goal.proteinG, "g", Modifier.weight(1f))
                    MacroRing("Carbs", consumedCarbsG, goal.carbsG, "g", Modifier.weight(1f))
                    MacroRing("Fat", consumedFatG, goal.fatG, "g", Modifier.weight(1f))
                }
            }
    }
}
