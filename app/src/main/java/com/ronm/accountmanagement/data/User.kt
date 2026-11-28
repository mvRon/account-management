package com.ronm.accountmanagement.data

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity
data class User (

    @PrimaryKey val id: Int,
    val name: String,
    val occupation: String,
    val email: String,
    val friendCount: Int
)

