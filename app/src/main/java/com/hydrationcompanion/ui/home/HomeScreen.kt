package com.hydrationcompanion.ui.home

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.hydrationcompanion.ui.components.ConfettiEffect
import com.hydrationcompanion.ui.components.QuickAddButton
import com.hydrationcompanion.ui.components.WaterProgressRing
import com.hydrationcompanion.ui.theme.*
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onNavigateToStats: () -> Unit,
    onNavigateToSettings: () -> Unit,
    onNavigateToTimeline: () -> Unit,
    onNavigateToBottles: () -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()
    val hydration = state.hydrationState
    val scrollState = rememberScrollState()

    Box(modifier = Modifier.fillMaxSize()) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Default.WaterDrop, null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(22.dp)
                            )
                            Spacer(Modifier.width(8.dp))
                            Text("Hydration", style = MaterialTheme.typography.titleLarge)
                        }
                    },
                    actions = {
                        IconButton(onClick = onNavigateToTimeline) {
                            Icon(Icons.Default.List, "Today's log")
                        }
                        IconButton(onClick = onNavigateToStats) {
                            Icon(Icons.Default.BarChart, "Statistics")
                        }
                        IconButton(onClick = onNavigateToSettings) {
                            Icon(Icons.Default.Settings, "Settings")
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = SoftBackground)
                )
            },
            containerColor = SoftBackground
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(scrollState)
                    .padding(horizontal = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(Modifier.height(16.dp))

                // ── Progress ring ──────────────────────────────────────────
                WaterProgressRing(
                    progress = hydration.progressFraction,
                    totalMl = hydration.todayTotalMl,
                    goalMl = hydration.dailyGoalMl,
                    size = 220.dp
                )

                Spacer(Modifier.height(20.dp))

                // ── Stat cards ─────────────────────────────────────────────
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    StatCard("Remaining", formatMl(hydration.remainingMl), Modifier.weight(1f))
                    StatCard(
                        "Last Drink",
                        hydration.lastDrinkTimestamp?.let { formatTime(it) } ?: "--",
                        Modifier.weight(1f)
                    )
                    StatCard("Goal", formatMl(hydration.dailyGoalMl), Modifier.weight(1f))
                }

                // ── Recovery card ──────────────────────────────────────────
                val recovery = state.recoveryState
                AnimatedVisibility(visible = recovery?.isBehind == true) {
                    if (recovery != null) {
                        Spacer(Modifier.height(12.dp))
                        RecoveryCard(
                            deficitMl = recovery.deficitMl,
                            suggestedMl = recovery.suggestedNextMl,
                            onLog = { viewModel.logWater(recovery.suggestedNextMl) }
                        )
                    }
                }

                // ── Goal celebration ───────────────────────────────────────
                AnimatedVisibility(visible = hydration.isGoalReached) {
                    Column {
                        Spacer(Modifier.height(12.dp))
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = GoalGreen.copy(0.15f))
                        ) {
                            Text(
                                "🎉 Daily goal reached! Amazing work!",
                                modifier = Modifier.padding(16.dp),
                                textAlign = TextAlign.Center,
                                style = MaterialTheme.typography.bodyMedium,
                                color = GoalGreen
                            )
                        }
                    }
                }

                Spacer(Modifier.height(24.dp))

                // ── Active bottle ──────────────────────────────────────────
                val bottle = state.activeBottle
                if (bottle != null) {
                    OutlinedButton(
                        onClick = viewModel::logActiveBottle,
                        modifier = Modifier.fillMaxWidth().height(52.dp),
                        shape = RoundedCornerShape(26.dp)
                    ) {
                        Text(
                            text = "${bottle.emoji} Finished ${bottle.name} (+${bottle.volumeMl}ml)",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                    Spacer(Modifier.height(8.dp))
                } else {
                    TextButton(onClick = onNavigateToBottles) {
                        Icon(Icons.Default.Add, null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Set up a bottle for quick logging")
                    }
                    Spacer(Modifier.height(4.dp))
                }

                // ── Quick add ─────────────────────────────────────────────
                Text(
                    "Quick Add",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listOf(100, 250, 500, 750).forEach { ml ->
                        QuickAddButton(
                            label = "+${ml}",
                            sublabel = "ml",
                            onClick = { viewModel.logWater(ml) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                Spacer(Modifier.height(8.dp))

                OutlinedButton(
                    onClick = viewModel::showCustomAmountDialog,
                    modifier = Modifier.fillMaxWidth().height(48.dp),
                    shape = RoundedCornerShape(24.dp)
                ) {
                    Icon(Icons.Default.Add, null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("Custom Amount")
                }

                Spacer(Modifier.height(32.dp))
            }
        }

        // ── Confetti overlay ───────────────────────────────────────────────
        ConfettiEffect(
            active = state.goalJustAchieved,
            onFinish = viewModel::dismissConfetti
        )
    }

    // ── Custom amount dialog ───────────────────────────────────────────────
    if (state.showCustomAmountDialog) {
        val pendingTs = state.pendingLogTimestampMs
        val timeLabel = if (pendingTs != null) {
            val diffMin = ((System.currentTimeMillis() - pendingTs) / 60_000).toInt()
            when {
                diffMin <= 2  -> "Logging for: just now"
                diffMin < 60  -> "Logging for: $diffMin min ago"
                else          -> "Logging for: ${diffMin / 60}h ${diffMin % 60}m ago"
            }
        } else null

        AlertDialog(
            onDismissRequest = viewModel::dismissCustomAmountDialog,
            title = { Text(if (pendingTs != null) "How much did you drink?" else "Custom Amount") },
            text = {
                Column {
                    if (timeLabel != null) {
                        Text(
                            text = timeLabel,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(Modifier.height(12.dp))
                    }
                    OutlinedTextField(
                        value = state.customAmountInput,
                        onValueChange = viewModel::onCustomAmountChange,
                        label = { Text("Amount (ml)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = viewModel::submitCustomAmount) { Text("Log") }
            },
            dismissButton = {
                TextButton(onClick = viewModel::dismissCustomAmountDialog) { Text("Cancel") }
            }
        )
    }
}

@Composable
private fun StatCard(label: String, value: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                value, fontSize = 15.sp, fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary, textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(2.dp))
            Text(
                label, fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant, textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun RecoveryCard(deficitMl: Int, suggestedMl: Int, onLog: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = WarningAmber.copy(alpha = 0.12f))
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("⏱", fontSize = 24.sp)
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    "Behind by ${formatMl(deficitMl)} today",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp,
                    color = WarningAmber
                )
                Text(
                    "Try ${formatMl(suggestedMl)} right now to catch up",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            TextButton(onClick = onLog) { Text("Log it") }
        }
    }
}

private fun formatMl(ml: Int): String =
    if (ml >= 1000) "${"%.1f".format(ml / 1000f)}L" else "${ml}ml"

private fun formatTime(ts: Long): String =
    SimpleDateFormat("h:mm a", Locale.getDefault()).format(Date(ts))
