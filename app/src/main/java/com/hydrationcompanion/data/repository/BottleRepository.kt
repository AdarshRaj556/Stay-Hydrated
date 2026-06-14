package com.hydrationcompanion.data.repository

import com.hydrationcompanion.data.dao.BottleDao
import com.hydrationcompanion.data.entity.Bottle
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class BottleRepository @Inject constructor(private val dao: BottleDao) {

    fun observeAll(): Flow<List<Bottle>> = dao.observeAll()

    suspend fun getAll(): List<Bottle> = dao.getAll()

    suspend fun add(bottle: Bottle): Long = dao.insert(bottle)

    suspend fun update(bottle: Bottle) = dao.update(bottle)

    suspend fun delete(bottle: Bottle) = dao.delete(bottle)

    /**
     * Seeds default bottle presets on first install (version 1 → 2 migration
     * already seeds via SQL; this is a safeguard for fresh installs on v2+).
     */
    suspend fun ensureDefaults() {
        if (dao.countPresets() > 0) return
        listOf(
            Bottle(name = "Small Cup",     volumeMl = 100,  emoji = "☕", isPreset = true),
            Bottle(name = "Standard Glass",volumeMl = 250,  emoji = "🥛", isPreset = true),
            Bottle(name = "Water Bottle",  volumeMl = 500,  emoji = "🫙", isPreset = true),
            Bottle(name = "Large Bottle",  volumeMl = 750,  emoji = "🍶", isPreset = true),
            Bottle(name = "1L Bottle",     volumeMl = 1000, emoji = "🏺", isPreset = true)
        ).forEach { dao.insert(it) }
    }
}
