package com.ronm.accountmanagement.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.ronm.accountmanagement.data.User
import com.ronm.accountmanagement.data.sampleUsers

@Composable
fun UserListScreen(
    users: List<User>,
    followedIds: Set<Int>,
    onToggleFollow: (Int) -> Unit,
    onUserClick: (Int) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .statusBarsPadding()
            .background(color = Color.Gray)
    ) {
        items(users) { user ->
            UserCard(
                user,
                isFollowing = user.id in followedIds,
                onToggleFollow = { onToggleFollow(user.id) },
                onClick = {
                    onUserClick(user.id)
                })
        }
    }
}