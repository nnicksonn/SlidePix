package com.example.slidepixapp.ui.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.slidepixapp.data.model.remote.randomuser.RandomUser
import com.example.slidepixapp.data.model.remote.randomuser.RandomUserService
import kotlinx.coroutines.launch

class SlideViewModel : ViewModel() {

    var users = mutableStateListOf<RandomUser>()
        private set

    fun loadUsers() {
        viewModelScope.launch {
            val response = RandomUserService.api.getRandomUser()
            users.clear()
            users.addAll(response.results)
        }
    }

    fun nextUser() {
        if (users.isNotEmpty()) {
            users.removeAt(0)
        }
    }

}