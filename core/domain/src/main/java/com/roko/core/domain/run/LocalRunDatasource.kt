package com.roko.core.domain.run

import com.roko.core.domain.util.DataError
import com.roko.core.domain.util.Result
import kotlinx.coroutines.flow.Flow

typealias RunId = String

interface LocalRunDatasource {
    fun getRuns(): Flow<List<Run>>
    suspend fun upsert(run: Run): Result<RunId, DataError.Local>
    suspend fun upsertRuns(runs: List<Run>): Result<List<RunId>, DataError.Local>
    suspend fun deleteRun(id: String)
    suspend fun deleteAllRuns()

}