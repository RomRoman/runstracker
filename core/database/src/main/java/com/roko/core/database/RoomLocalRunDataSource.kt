package com.roko.core.database

import android.database.sqlite.SQLiteFullException
import com.roko.core.database.dao.RunDao
import com.roko.core.database.mappers.toRun
import com.roko.core.database.mappers.toRunEntity
import com.roko.core.domain.run.LocalRunDatasource
import com.roko.core.domain.run.Run
import com.roko.core.domain.run.RunId
import com.roko.core.domain.util.DataError
import com.roko.core.domain.util.Result
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class RoomLocalRunDataSource(
    private val runDao: RunDao
): LocalRunDatasource {
    override fun getRuns(): Flow<List<Run>> {
        return runDao.getRuns()
            .map { runEntities ->
                runEntities.map { it.toRun() }
            }
    }

    override suspend fun upsert(run: Run): Result<RunId, DataError.Local> {
        return try {
            val entity = run.toRunEntity()
            runDao.upsertRun(entity)
            Result.Success(entity.id)
        } catch (e: SQLiteFullException) {
            Result.Error(DataError.Local.DISK_FULL)
        }
    }

    override suspend fun upsertRuns(runs: List<Run>): Result<List<RunId>, DataError.Local> {
        return try {
            val entities = runs.map { it.toRunEntity() }
            runDao.upsertRuns(entities)
            Result.Success(entities.map { it.id })
        } catch (e: SQLiteFullException) {
            Result.Error(DataError.Local.DISK_FULL)
        }
    }

    override suspend fun deleteRun(id: String) {
        runDao.delete(id)
    }

    override suspend fun deleteAllRuns() {
        runDao.deleteAllRuns()
    }

}