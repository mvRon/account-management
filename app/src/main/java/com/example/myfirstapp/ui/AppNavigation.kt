package com.example.myfirstapp.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myfirstapp.data.FOLLOWED_IDS_KEY
import com.example.myfirstapp.data.dataStore
import com.example.myfirstapp.data.sampleUsers
import com.example.myfirstapp.data.toggleFollowed
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import kotlin.collections.mapNotNull

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val context = LocalContext.current
    val followedIdsFlow = remember {
        context.dataStore.data
            .map { data ->
                (data[FOLLOWED_IDS_KEY] ?: emptySet())
                    .mapNotNull { it.toIntOrNull() }
                    .toSet()
            }
    }
    val followedIds by followedIdsFlow.collectAsState(initial = emptySet<Int>())
    val scope = rememberCoroutineScope()

    NavHost(navController = navController, startDestination = "user_list") {
        composable("user_list") {
            UserListScreen(
                followedIds = followedIds,
                onToggleFollow = { id -> scope.launch { toggleFollowed(context, id) } },
                onUserClick = { id -> navController.navigate("user_detail/$id") }
            )
        }
        composable("user_detail/{id}") { backStackEntry ->

            val id = backStackEntry.arguments?.getString("id")?.toIntOrNull()
            val user = if (id != null) sampleUsers.find { it.id == id } else null
            if (user != null) {
                UserDetailScreen(
                    user = user,
                    onBack = {
                        if (navController.previousBackStackEntry != null) {
                            navController.popBackStack()
                        }
                    }
                )

            } else {
                Text("Không tìm thấy người này", modifier = Modifier.statusBarsPadding())
            }
        }
    }
}