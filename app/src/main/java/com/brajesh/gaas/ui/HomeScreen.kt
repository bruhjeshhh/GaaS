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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.List
import androidx.compose.material.icons.outlined.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.brajesh.gaas.data.MealEntry
import com.brajesh.gaas.network.UpdateState
import com.brajesh.gaas.repository.DayTotals
import com.brajesh.gaas.ui.theme.macroColors
import kotlinx.coroutines.launch
import java.util.Calendar
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun HomeScreen(
    totals: DayTotals,
    meals: List<MealEntry>,
    accountName: String?,
    updateState: UpdateState,
    onGetUpdate: (String) -> Unit,
    onDismissUpdate: () -> Unit,
    onAddMeal: () -> Unit,
    onDeleteMeal: (MealEntry) -> Unit,
    onUndoDelete: (MealEntry) -> Unit,
    onNavigate: (BottomTab) -> Unit
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    fun deleteWithUndo(meal: MealEntry) {
        onDeleteMeal(meal)
        scope.launch {
            val result = snackbarHostState.showSnackbar(
                message = "Meal removed",
                actionLabel = "Undo",
                duration = SnackbarDuration.Short
            )
            if (result == SnackbarResult.ActionPerformed) onUndoDelete(meal)
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        bottomBar = { GaaSBottomBar(BottomTab.HOME, onNavigate) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val update = updateState as? UpdateState.Available
            if (update != null && !update.dismissed) {
                item {
                    Spacer(Modifier.height(4.dp))
                    UpdateBanner(update = update, onGetIt = onGetUpdate, onDismiss = onDismissUpdate)
                }
            }
            item { HeroBlock(totals, accountName, onAddMeal) }
            item { SectionHeader("Logged today") }
            if (meals.isEmpty()) {
                item {
                    EmptyState(
                        text = "Nothing logged yet — tap Log a meal when you’re ready.",
                        icon = Icons.AutoMirrored.Outlined.List
                    )
                }
            }
            items(meals.reversed(), key = { it.id }) { meal ->
                MealRow(
                    meal,
                    modifier = Modifier.animateItemPlacement(),
                    onDelete = { deleteWithUndo(meal) }
                )
            }
            item { Spacer(Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun HeroBlock(totals: DayTotals, accountName: String?, onAddMeal: () -> Unit) {
    val goal = totals.goal
    val hasGoal = goal != null && goal.calories > 0
    val over = hasGoal && totals.remainingCalories < 0
    val remaining = if (over) -totals.remainingCalories else totals.remainingCalories
    val progress = if (goal != null && goal.calories > 0) {
        (totals.consumedCalories / goal.calories).coerceIn(0.0, 1.0).toFloat()
    } else 0f
    val macroColors = MaterialTheme.macroColors

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 12.dp, bottom = 8.dp)
    ) {
        Text(
            greeting(accountName),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(6.dp))
        Text(
            if (hasGoal) remaining.roundToInt().toString() else "Ready",
            style = MaterialTheme.typography.displayMedium
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (over) {
                Icon(
                    imageVector = Icons.Outlined.Warning,
                    contentDescription = null,
                    tint = macroColors.overGoal,
                    modifier = Modifier.padding(end = 6.dp).height(18.dp)
                )
            }
            Text(
                when {
                    !hasGoal -> "Set a daily goal in Settings to see what’s left."
                    over -> "kcal over goal (${goal?.calories?.roundToInt() ?: 0} target)"
                    else -> "kcal left of ${goal?.calories?.roundToInt() ?: 0}"
                },
                style = MaterialTheme.typography.bodyLarge,
                color = if (over) macroColors.overGoal else MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Spacer(Modifier.height(16.dp))
        LinearProgressIndicator(
            progress = { progress },
            color = if (over) macroColors.overGoal else macroColors.calories,
            trackColor = MaterialTheme.colorScheme.surfaceContainerHigh,
            modifier = Modifier
                .fillMaxWidth()
                .height(3.dp)
                .clip(RoundedCornerShape(2.dp))
        )
        Spacer(Modifier.height(18.dp))
        Row(Modifier.fillMaxWidth()) {
            MacroStat("Protein", totals.consumedProteinG, goal?.proteinG ?: 0.0, Modifier.weight(1f))
            MacroStat("Carbs", totals.consumedCarbsG, goal?.carbsG ?: 0.0, Modifier.weight(1f))
            MacroStat("Fat", totals.consumedFatG, goal?.fatG ?: 0.0, Modifier.weight(1f))
        }
        Spacer(Modifier.height(20.dp))
        Button(
            onClick = onAddMeal,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Log a meal")
        }
        Spacer(Modifier.height(8.dp))
        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
    }
}

@Composable
private fun MacroStat(
    label: String,
    consumed: Double,
    goal: Double,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier, horizontalAlignment = Alignment.Start) {
        Text(
            label.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            if (goal > 0) "${consumed.roundToInt()} / ${goal.roundToInt()}g"
            else "${consumed.roundToInt()}g",
            style = MaterialTheme.typography.titleLarge
        )
    }
}

private fun greeting(name: String?): String {
    val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
    val time = when {
        hour < 12 -> "morning"
        hour < 17 -> "afternoon"
        else -> "evening"
    }
    val first = name?.trim()?.substringBefore(' ')?.takeIf { it.isNotBlank() }
    return if (first == null) "Good $time" else "Good $time, $first"
}
