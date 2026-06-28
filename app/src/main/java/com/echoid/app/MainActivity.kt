package com.echoid.app

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.currentBackStackEntryAsState
import com.echoid.app.ui.components.MiniPlayer
import com.echoid.app.ui.navigation.AppNavigation
import com.echoid.app.ui.navigation.Screen
import com.echoid.app.ui.theme.EchoIDTheme
import com.echoid.app.ui.viewmodel.SharedViewModel
import com.echoid.app.worker.ScrobbleWorker
import com.echoid.app.worker.SyncWorker
import androidx.work.*
import dagger.hilt.android.AndroidEntryPoint
import java.util.concurrent.TimeUnit

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        scheduleWorkers()

        setContent {
            EchoIDTheme {
                MainContent()
            }
        }
    }

    private fun scheduleWorkers() {
        val scrobbleRequest = PeriodicWorkRequestBuilder<ScrobbleWorker>(
            15, TimeUnit.MINUTES
        ).setConstraints(
            Constraints.Builder()
                .setRequiredNetworkType(NetworkType.CONNECTED)
                .build()
        ).build()

        val syncRequest = PeriodicWorkRequestBuilder<SyncWorker>(
            6, TimeUnit.HOURS
        ).setConstraints(
            Constraints.Builder()
                .setRequiredNetworkType(NetworkType.CONNECTED)
                .setRequiresBatteryNotLow(true)
                .build()
        ).build()

        WorkManager.getInstance(this).apply {
            enqueueUniquePeriodicWork(
                ScrobbleWorker.WORK_NAME,
                ExistingPeriodicWorkPolicy.KEEP,
                scrobbleRequest
            )
            enqueueUniquePeriodicWork(
                SyncWorker.WORK_NAME,
                ExistingPeriodicWorkPolicy.KEEP,
                syncRequest
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainContent() {
    val sharedViewModel: SharedViewModel = hiltViewModel()
    val currentlyPlaying by sharedViewModel.currentlyPlaying.collectAsState()
    val isPlaying by sharedViewModel.isPlaying.collectAsState()
    val dynamicAccent by sharedViewModel.dynamicAccent.collectAsState()
    val navController = androidx.navigation.compose.rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val showMiniPlayer = currentlyPlaying != null && currentRoute in listOf(
        Screen.Home.route, Screen.Discover.route, Screen.Library.route,
        Screen.Stats.route, Screen.AI.route, Screen.Communities.route
    )

    Box(modifier = Modifier.fillMaxSize()) {
        AppNavigation()

        if (showMiniPlayer) {
            MiniPlayer(
                song = currentlyPlaying,
                isPlaying = isPlaying,
                accentColor = dynamicAccent,
                modifier = Modifier.align(Alignment.BottomCenter)
            )
        }
    }
}