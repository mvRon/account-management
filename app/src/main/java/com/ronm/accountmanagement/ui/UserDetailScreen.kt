package com.ronm.accountmanagement.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ronm.accountmanagement.data.User


@Composable
fun UserDetailScreen(user: User, onBack: () -> Unit) {
    Column(modifier = Modifier
        .statusBarsPadding()
        .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            UserAvatar(name = user.name)
            Spacer(Modifier.width(16.dp))
            Text(
                text = user.name,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(1f)
            )
        }
        Text(text = user.occupation, fontSize = 20.sp)
        Text(text = user.email, fontSize = 16.sp)
        Text(text = "${user.friendCount} bạn chung", fontSize = 16.sp)

        Button(
            onClick = {
                onBack()
            }
        ) {
            Text("Quay lại")
        }
    }
}

