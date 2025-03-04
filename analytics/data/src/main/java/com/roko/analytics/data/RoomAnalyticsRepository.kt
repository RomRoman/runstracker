package com.roko.analytics.data

import com.roko.analytics.domain.AnalyticsRepository
import com.roko.analytics.domain.AnalyticsValues
import com.roko.core.database.dao.AnalyticsDao
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.withContext
import kotlin.time.Duration.Companion.milliseconds

class RoomAnalyticsRepository(
    private val analyticsDao: AnalyticsDao
):AnalyticsRepository {

    override suspend fun getAnalyticsValues(): AnalyticsValues = withContext(Dispatchers.IO) {
        val totalDistance = async { analyticsDao.getTotalDistance() }
        val totalTime = async { analyticsDao.getTotalTime() }
        val maxSpeedEver = async { analyticsDao.getMaxRunSpeedEver() }
        val avgDistancePerRun = async { analyticsDao.getAvgDistancePerRun() }
        val avgPacePerRun = async { analyticsDao.getAvgPacePerRun() }
        AnalyticsValues(
            totalDistanceRunMeters = totalDistance.await(),
            totalTimeRunMillis = totalTime.await().milliseconds,
            fastestEverRunKmh = maxSpeedEver.await(),
            avgDistancePerRunMeters = avgDistancePerRun.await(),
            avgPacePerRunSec = avgPacePerRun.await(),
        )
    }
}