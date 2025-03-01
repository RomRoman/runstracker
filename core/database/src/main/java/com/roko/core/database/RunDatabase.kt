package com.roko.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.roko.core.database.dao.RunDao
import com.roko.core.database.entities.RunEntity


@Database(
    entities = [RunEntity::class],
    version = 1
)
abstract class RunDatabase: RoomDatabase() {
    abstract val runDao: RunDao
}