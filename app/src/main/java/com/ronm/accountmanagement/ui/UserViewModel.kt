package com.ronm.accountmanagement.ui

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.ronm.accountmanagement.data.User
import com.ronm.accountmanagement.data.UserDao
import com.ronm.accountmanagement.data.appDatabase
import com.ronm.accountmanagement.data.sampleUsers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class UserViewModel(private val userDao: UserDao) : ViewModel() {

    init {
        seedSampleUsersIfEmpty()
    }

    fun seedSampleUsersIfEmpty() {
        viewModelScope.launch {
            if (userDao.countUsers() == 0) {
                userDao.insertUsers(sampleUsers)
            }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as Application
                UserViewModel(app.appDatabase().userDao())
            }
        }
    }

    val users: Flow<List<User>> = userDao.getAllUsers()
}