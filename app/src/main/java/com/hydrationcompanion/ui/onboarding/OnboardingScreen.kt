package com.hydrationcompanion.ui.onboarding

import android.content.Intent
import android.os.Build
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hydrationcompanion.service.BatteryOptimizationHelper
import com.hydrationcompanion.service.UsageStatsHelper
import com.hydrationcompanion.ui.theme.SoftBackground
import com.hydrationcompanion.ui.theme.WaterBlue
import com.hydrationcompanion.ui.theme.WarningAmber

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OnboardingScreen(
    viewModel: OnboardingViewModel,
    onComplete: () -> Unit
) {
    val state by viewModel.state.collectAsState()
    val context = LocalContext.current

    var notificationGranted by remember { mutableStateOf(false) }
    var usageGranted by remember { mutableStateOf(UsageStatsHelper.hasUsageAccessPermission(context)) }
    var batteryOptimized by remember { mutableStateOf(BatteryOptimizationHelper.isOptimized(context)) }

    val notifLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted -> notificationGranted = granted }

    val batteryLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { batteryOptimized = BatteryOptimizationHelper.isOptimized(context) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SoftBackground)
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(48.dp))

        // ── Hero ──────────────────────────────────────────────────────────
        Icon(
            Icons.Default.WaterDrop, null,
            tint = WaterBlue, modifier = Modifier.size(80.dp)
        )
        Spacer(Modifier.height(20.dp))
        Text(
            "Hydration Companion",
            fontSize = 30.sp, fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary, textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(8.dp))
        Text(
            "Smart reminders that appear only when you're already on your phone — never random, never annoying.",
            fontSize = 15.sp, color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center, lineHeight = 22.sp
        )

        Spacer(Modifier.height(32.dp))

        // ── Daily goal ────────────────────────────────────────────────────
        OnboardingCard("Daily Water Goal") {
            val goals = listOf(1500, 2000, 2500, 3000, 3500)
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.fillMaxWidth()) {
                goals.forEach { ml ->
                    FilterChip(
                        selected = state.dailyGoalMl == ml,
                        onClick = { viewModel.setDailyGoal(ml) },
                        label = { Text("${ml}ml", fontSize = 11.sp) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
            Spacer(Modifier.height(4.dp))
            Text("Selected: ${state.dailyGoalMl}ml", fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
        }

        Spacer(Modifier.height(12.dp))

        // ── Reminder threshold ────────────────────────────────────────────
        OnboardingCard("Remind Me After") {
            val thresholds = listOf(60 to "1h", 90 to "1.5h", 120 to "2h", 180 to "3h")
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                thresholds.forEach { (min, label) ->
                    FilterChip(
                        selected = state.reminderThresholdMinutes == min,
                        onClick = { viewModel.setReminderThreshold(min) },
                        label = { Text(label) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
            Spacer(Modifier.height(4.dp))
            Text("No water for ${state.reminderThresholdMinutes} min → look for you on your phone",
                fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }

        Spacer(Modifier.height(12.dp))

        // ── Permissions ───────────────────────────────────────────────────
        OnboardingCard("Permissions") {
            // Notifications (Android 13+)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                PermissionRow(
                    label = "Notifications",
                    description = "Required to show reminders",
                    granted = notificationGranted,
                    onGrant = {
                        notifLauncher.launch(android.Manifest.permission.POST_NOTIFICATIONS)
                    }
                )
                Spacer(Modifier.height(8.dp))
            } else {
                notificationGranted = true
            }

            // Usage access
            PermissionRow(
                label = "Usage Access",
                description = "Detects when you open trigger apps",
                granted = usageGranted,
                onGrant = {
                    context.startActivity(
                        Intent(Settings.ACTION_USAGE_ACCESS_SETTINGS)
                            .apply { flags = Intent.FLAG_ACTIVITY_NEW_TASK }
                    )
                    usageGranted = UsageStatsHelper.hasUsageAccessPermission(context)
                }
            )
        }

        Spacer(Modifier.height(12.dp))

        // ── Battery optimization ──────────────────────────────────────────
        if (batteryOptimized) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = WarningAmber.copy(0.1f))
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text(
                        "⚡ Recommended: Disable Battery Optimization",
                        style = MaterialTheme.typography.titleSmall, color = WarningAmber
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        "Without this, reminders may be delayed or skipped on some phones.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.height(8.dp))
                    OutlinedButton(onClick = {
                        batteryLauncher.launch(
                            BatteryOptimizationHelper.buildSettingsIntent(context)
                                .apply { flags = Intent.FLAG_ACTIVITY_NEW_TASK }
                        )
                    }) { Text("Fix in Settings") }
                }
            }
            Spacer(Modifier.height(12.dp))
        }

        // ── CTA ───────────────────────────────────────────────────────────
        Button(
            onClick = { viewModel.completeOnboarding(onComplete) },
            modifier = Modifier.fillMaxWidth().height(52.dp),
            shape = RoundedCornerShape(26.dp),
            enabled = !state.isSaving
        ) {
            if (state.isSaving) {
                CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp,
                    color = MaterialTheme.colorScheme.onPrimary)
            } else {
                Text("Get Started 💧", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            }
        }

        Spacer(Modifier.height(32.dp))
    }
}

@Composable
private fun OnboardingCard(title: String, content: @Composable ColumnScope.() -> Unit) {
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
private fun PermissionRow(label: String, description: String, granted: Boolean, onGrant: () -> Unit) {
    Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween, Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) {
            Text(label, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurface, fontWeight = FontWeight.Medium)
            Text(description, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        if (granted) {
            Text("✓ Granted", color = MaterialTheme.colorScheme.primary, fontSize = 13.sp)
        } else {
            TextButton(onClick = onGrant) { Text("Grant") }
        }
    }
}
