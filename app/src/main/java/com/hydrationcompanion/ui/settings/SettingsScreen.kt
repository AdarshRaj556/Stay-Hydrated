package com.hydrationcompanion.ui.settings

import android.content.Intent
import android.net.Uri
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.material.icons.filled.Warning
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.hydrationcompanion.service.BatteryOptimizationHelper
import com.hydrationcompanion.ui.theme.SoftBackground
import com.hydrationcompanion.ui.theme.WarningAmber

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    onBack: () -> Unit,
    onNavigateToBottles: () -> Unit,
    viewModel: SettingsViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()
    val settings = state.settings
    val context = LocalContext.current

    val sharelauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) {}

    LaunchedEffect(state.shareIntent) {
        state.shareIntent?.let { intent ->
            sharelauncher.launch(Intent.createChooser(intent, "Share"))
            viewModel.clearShareIntent()
        }
    }

    val triggerApps = listOf(
        "com.instagram.android" to "Instagram",
        "com.whatsapp" to "WhatsApp",
        "com.google.android.youtube" to "YouTube",
        "org.telegram.messenger" to "Telegram",
        "com.snapchat.android" to "Snapchat",
        "com.android.chrome" to "Chrome"
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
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
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
        ) {
            Spacer(Modifier.height(8.dp))

            // ── Battery optimization warning ────────────────────────────
            if (state.isBatteryOptimized) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = WarningAmber.copy(0.12f))
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Text("⚡ Battery Optimization Active",
                            style = MaterialTheme.typography.titleSmall, color = WarningAmber)
                        Spacer(Modifier.height(4.dp))
                        Text("Reminders may not arrive on time. Tap to whitelist this app.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Spacer(Modifier.height(8.dp))
                        TextButton(onClick = {
                            context.startActivity(
                                BatteryOptimizationHelper.buildSettingsIntent(context)
                                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                            )
                        }) { Text("Open Battery Settings") }
                    }
                }
                Spacer(Modifier.height(12.dp))
            }

            // ── Hydration goals ─────────────────────────────────────────
            SettingsSection("Hydration Goals") {
                SliderSetting("Daily Goal", settings.dailyGoalMl.toFloat(), 1000f..5000f, 15,
                    "${settings.dailyGoalMl}ml") { viewModel.updateDailyGoal(it.toInt()) }
                SliderSetting("Remind After (min)", settings.reminderThresholdMinutes.toFloat(),
                    30f..360f, 10, "${settings.reminderThresholdMinutes} min") {
                    viewModel.updateThreshold(it.toInt())
                }
                SliderSetting("Cooldown (min)", settings.cooldownMinutes.toFloat(),
                    15f..120f, 6, "${settings.cooldownMinutes} min") {
                    viewModel.updateCooldown(it.toInt())
                }
            }

            Spacer(Modifier.height(12.dp))

            // ── Quiet hours ─────────────────────────────────────────────
            SettingsSection("Quiet Hours") {
                SwitchSetting("Enable Quiet Hours", settings.quietHoursEnabled,
                    viewModel::updateQuietHoursEnabled)
                if (settings.quietHoursEnabled) {
                    SliderSetting("Silence from", settings.quietHoursStart.toFloat(),
                        0f..23f, 22, formatHour(settings.quietHoursStart)) {
                        viewModel.updateQuietHoursStart(it.toInt())
                    }
                    SliderSetting("Until", settings.quietHoursEnd.toFloat(),
                        0f..23f, 22, formatHour(settings.quietHoursEnd)) {
                        viewModel.updateQuietHoursEnd(it.toInt())
                    }
                }
                SwitchSetting("Weekend Reminders", settings.weekendRemindersEnabled,
                    viewModel::updateWeekendReminders)
            }

            Spacer(Modifier.height(12.dp))

            // ── Notification ────────────────────────────────────────────
            SettingsSection("Notification") {
                SwitchSetting("Sound", settings.notificationSound, viewModel::updateSound)
                SwitchSetting("Vibration", settings.notificationVibration, viewModel::updateVibration)
            }

            Spacer(Modifier.height(12.dp))

            // ── Trigger apps ────────────────────────────────────────────
            SettingsSection("Trigger Apps") {
                if (!state.hasUsageAccess) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFB71C1C).copy(alpha = 0.1f))
                    ) {
                        Column(Modifier.padding(12.dp)) {
                            Text(
                                "Usage Access required",
                                style = MaterialTheme.typography.titleSmall,
                                color = Color(0xFFB71C1C)
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                "Grant Usage Access so the app can detect when you open Instagram, WhatsApp, etc.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(Modifier.height(8.dp))
                            Button(
                                onClick = {
                                    val intent = Intent(Settings.ACTION_USAGE_ACCESS_SETTINGS).apply {
                                        data = Uri.parse("package:${context.packageName}")
                                        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                    }
                                    runCatching { context.startActivity(intent) }.onFailure {
                                        context.startActivity(
                                            Intent(Settings.ACTION_USAGE_ACCESS_SETTINGS)
                                                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                        )
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFFB71C1C)
                                )
                            ) { Text("Grant Usage Access") }
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                }
                Text(
                    "Reminders appear when you open these apps",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(8.dp))
                val enabled = settings.enabledAppSet()
                triggerApps.forEach { (pkg, name) ->
                    SwitchSetting(name, pkg in enabled) { viewModel.toggleTriggerApp(pkg) }
                }
            }

            Spacer(Modifier.height(12.dp))

            // ── Bottles ─────────────────────────────────────────────────
            SettingsSection("Bottles") {
                OutlinedButton(
                    onClick = onNavigateToBottles,
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Manage Bottles & Presets") }
            }

            Spacer(Modifier.height(12.dp))

            // ── Export & Backup ─────────────────────────────────────────
            SettingsSection("Export & Backup") {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(
                        onClick = viewModel::exportCsv,
                        modifier = Modifier.weight(1f)
                    ) { Text("Export CSV") }
                    OutlinedButton(
                        onClick = viewModel::exportBackup,
                        modifier = Modifier.weight(1f)
                    ) { Text("Backup JSON") }
                }
                Text(
                    "CSV for spreadsheets • JSON for full backup/restore",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }

            Spacer(Modifier.height(12.dp))

            // ── Analytics ───────────────────────────────────────────────
            SettingsSection("Advanced") {
                var showResetConfirm by remember { mutableStateOf(false) }
                OutlinedButton(
                    onClick = { showResetConfirm = true },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = MaterialTheme.colorScheme.error
                    )
                ) { Text("Reset Analytics Data") }

                if (showResetConfirm) {
                    AlertDialog(
                        onDismissRequest = { showResetConfirm = false },
                        title = { Text("Reset Analytics?") },
                        text = { Text("This will clear all learned drinking patterns. Your water log entries will not be affected.") },
                        confirmButton = {
                            TextButton(onClick = {
                                viewModel.resetAnalytics()
                                showResetConfirm = false
                            }) { Text("Reset", color = MaterialTheme.colorScheme.error) }
                        },
                        dismissButton = {
                            TextButton(onClick = { showResetConfirm = false }) { Text("Cancel") }
                        }
                    )
                }
            }

            state.exportMessage?.let { msg ->
                Spacer(Modifier.height(8.dp))
                Text(msg, style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                LaunchedEffect(msg) { viewModel.clearMessage() }
            }

            Spacer(Modifier.height(32.dp))
        }
    }
}

@Composable
private fun SettingsSection(title: String, content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
            Spacer(Modifier.height(12.dp))
            content()
        }
    }
}

@Composable
private fun SliderSetting(
    label: String, value: Float, range: ClosedFloatingPointRange<Float>,
    steps: Int, displayValue: String, onValueChange: (Float) -> Unit
) {
    var pos by remember(value) { mutableFloatStateOf(value) }
    Column {
        Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween, Alignment.CenterVertically) {
            Text(label, style = MaterialTheme.typography.bodyMedium)
            Text(displayValue, style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary)
        }
        Slider(value = pos, onValueChange = { pos = it },
            onValueChangeFinished = { onValueChange(pos) },
            valueRange = range, steps = steps, modifier = Modifier.fillMaxWidth())
    }
}

@Composable
private fun SwitchSetting(label: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(Modifier.fillMaxWidth().padding(vertical = 6.dp),
        Arrangement.SpaceBetween, Alignment.CenterVertically) {
        Text(label, style = MaterialTheme.typography.bodyMedium)
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}

private fun formatHour(hour: Int): String {
    val suffix = if (hour < 12) "AM" else "PM"
    val h = if (hour % 12 == 0) 12 else hour % 12
    return "$h $suffix"
}
