package com.roko.run.presentation.runs_overview


import android.location.Geocoder
import android.os.Build
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.roko.core.domain.SessionStorage
import com.roko.core.domain.run.RunRepository
import com.roko.core.domain.SyncRunScheduler
import com.roko.core.domain.location.Location
import com.roko.run.presentation.runs_overview.mappers.toRunUi
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import timber.log.Timber
import java.io.IOException
import kotlin.time.Duration.Companion.minutes

class RunsOverviewViewModel(
    private val runRepository: RunRepository,
    private val syncRunScheduler: SyncRunScheduler,
    private val applicationScope: CoroutineScope,
    private val sessionStorage: SessionStorage,
    private val geocoder: Geocoder
): ViewModel() {

    var state by mutableStateOf(RunsOverviewState())
        private set

    init {

        viewModelScope.launch {
            syncRunScheduler.scheduleSync(
                type = SyncRunScheduler.SyncType.FetchRuns(30.minutes)
            )
        }

        runRepository.getRuns().onEach { runs ->
            val runsUi = runs.map { it.toRunUi() }
            state = state.copy(runs = runsUi)
        }.launchIn(viewModelScope)

        viewModelScope.launch {
            runRepository.syncPendingRuns()
            runRepository.fetchRuns()
        }

    }

    fun onAction(action: RunsOverviewAction) {
        when(action) {
            RunsOverviewAction.OnLogoutClick -> logout()
            is RunsOverviewAction.DeleteRun -> {
                viewModelScope.launch {
                    runRepository.deleteRun(action.runUi.id)
                }
            }
            else -> Unit
        }

    }

    fun onRefresh() {
        state = state.copy(isRefreshing = true)
        viewModelScope.launch {
            runRepository.refreshRuns()
            state = state.copy(isRefreshing = false)
        }
    }

    suspend fun getLocationAddress(location: Location): String? {
        return if (Build.VERSION.SDK_INT < 33) {
            withContext(Dispatchers.IO) {
                try {
                    geocoder.getFromLocation(
                        location.latitude,
                        location.longitude,
                        1
                    )
                        ?.getOrNull(0)
                        ?.getAddressLine(0)
                } catch (ex: IOException) {
                    Timber.tag("Geocoder").e("Error getting location address")
                    return@withContext ""
                }
            }
        } else {
            suspendCancellableCoroutine { cancelable ->
                try {
                    geocoder.getFromLocation(
                        location.latitude,
                        location.longitude,
                        1
                    ) { list ->
                        list.firstOrNull()?.let {
                            cancelable.resumeWith(
                                Result.success(it.getAddressLine(0))
                            )
                        }
                    }
                } catch (ex: IOException) {
                    Timber.tag("Geocoder").e("Error getting location address")
                    cancelable.resumeWith(
                        Result.success("")
                    )
                }
            }
        }
    }

    private fun logout() {
        applicationScope.launch {
            syncRunScheduler.cancelAllSyncs()
            runRepository.deleteAllRuns()
            runRepository.logout()
            sessionStorage.set(null)
        }

    }
}