package com.hydrationcompanion.service

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.core.content.FileProvider
import com.hydrationcompanion.data.entity.WaterEntry
import com.hydrationcompanion.data.repository.SettingsRepository
import com.hydrationcompanion.data.repository.WaterRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Handles CSV export and JSON backup/restore of hydration data.
 * Architecture note: implement [CloudSyncProvider] to add remote backup later
 * without touching this class.
 */
@Singleton
class ExportHelper @Inject constructor(
    @ApplicationContext private val context: Context,
    private val waterRepository: WaterRepository,
    private val settingsRepository: SettingsRepository
) {

    private val dateFmt = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
    private val timeFmt = SimpleDateFormat("HH:mm:ss", Locale.getDefault())
    private val filenameFmt = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault())

    // ── CSV ───────────────────────────────────────────────────────────────────

    /**
     * Writes all water entries to a CSV file and returns a shareable [Uri].
     */
    suspend fun exportCsv(): Uri {
        val entries = waterRepository.getAllEntries()
        val dir = File(context.getExternalFilesDir(null), "exports").also { it.mkdirs() }
        val file = File(dir, "hydration_${filenameFmt.format(Date())}.csv")

        file.bufferedWriter().use { writer ->
            writer.write("id,date,time,amount_ml,timestamp_ms\n")
            entries.forEach { entry ->
                val date = dateFmt.format(Date(entry.timestamp))
                val time = timeFmt.format(Date(entry.timestamp))
                writer.write("${entry.id},$date,$time,${entry.amountMl},${entry.timestamp}\n")
            }
        }
        return contentUri(file)
    }

    // ── JSON backup ───────────────────────────────────────────────────────────

    suspend fun exportBackup(): Uri {
        val entries = waterRepository.getAllEntries()
        val settings = settingsRepository.getSettings()

        val root = JSONObject().apply {
            put("version", 1)
            put("exported_at", System.currentTimeMillis())
            put("settings", JSONObject().apply {
                put("daily_goal_ml", settings.dailyGoalMl)
                put("reminder_threshold_minutes", settings.reminderThresholdMinutes)
                put("cooldown_minutes", settings.cooldownMinutes)
                put("daily_goal_ml", settings.dailyGoalMl)
            })
            put("entries", JSONArray().apply {
                entries.forEach { e ->
                    put(JSONObject().apply {
                        put("id", e.id)
                        put("timestamp", e.timestamp)
                        put("amount_ml", e.amountMl)
                    })
                }
            })
        }

        val dir = File(context.getExternalFilesDir(null), "backups").also { it.mkdirs() }
        val file = File(dir, "hydration_backup_${filenameFmt.format(Date())}.json")
        file.writeText(root.toString(2))
        return contentUri(file)
    }

    suspend fun importBackup(uri: Uri): Result<Int> = runCatching {
        val json = context.contentResolver.openInputStream(uri)?.bufferedReader()?.readText()
            ?: error("Cannot read backup file")
        val root = JSONObject(json)
        val arr = root.getJSONArray("entries")
        var count = 0
        for (i in 0 until arr.length()) {
            val obj = arr.getJSONObject(i)
            waterRepository.logWater(
                amountMl = obj.getInt("amount_ml"),
                atTimestamp = obj.getLong("timestamp")
            )
            count++
        }
        count
    }

    // ── Sharing ───────────────────────────────────────────────────────────────

    fun buildShareIntent(uri: Uri, mimeType: String): Intent =
        Intent(Intent.ACTION_SEND).apply {
            type = mimeType
            putExtra(Intent.EXTRA_STREAM, uri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }

    private fun contentUri(file: File): Uri =
        FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
}
