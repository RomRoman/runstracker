package com.roko.core.database

import androidx.room.AutoMigration
import androidx.room.Database
import androidx.room.RoomDatabase
import com.roko.core.database.dao.AnalyticsDao
import com.roko.core.database.dao.RunDao
import com.roko.core.database.dao.RunPendingSyncDao
import com.roko.core.database.entities.DeletedRunSyncEntity
import com.roko.core.database.entities.RunEntity
import com.roko.core.database.entities.RunPendingSyncEntity


@Database(
    entities = [
        RunEntity::class,
        RunPendingSyncEntity::class,
        DeletedRunSyncEntity::class
    ],
    exportSchema = true,
    version = 2,
    autoMigrations = [
        AutoMigration(from = 1, to = 2)
    ]
)
abstract class RunDatabase: RoomDatabase() {
    abstract val runDao: RunDao
    abstract val runPendingSyncDao: RunPendingSyncDao
    abstract val analyticsDao: AnalyticsDao
}