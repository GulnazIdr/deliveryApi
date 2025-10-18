package com.example.deliveryapp.domain

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.deliveryapp.data.DataStoreRepository
import com.example.deliveryapp.navigation.top.MainScreen
import com.example.deliveryapp.navigation.top.OnBoardingFirst
import com.example.deliveryapp.navigation.top.SignUpScreen
import com.example.deliveryapp.navigation.top.SplashScreen
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NavigationViewmodel @Inject constructor(
    private val dataStoreRepository: DataStoreRepository
): ViewModel() {
    private val skippedStateFlow = dataStoreRepository.getUserSkipped()
    private val loggedInFlow = dataStoreRepository.getUserLoggedIn()
    private val boardingViewedFlow = dataStoreRepository.getBoardingViewed()

    val navigationState = combine(skippedStateFlow, loggedInFlow, boardingViewedFlow)
        { isSkipped, isLogged, isViewed ->
            when{
                !isViewed -> OnBoardingFirst
                !isLogged && !isSkipped -> SignUpScreen
                !isLogged && isSkipped -> MainScreen
                else -> MainScreen
            }
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000L),
            initialValue = SplashScreen
        )

    fun setUserSkipped(){
        viewModelScope.launch {
            dataStoreRepository.setUserSkipped(true)
        }
    }

    fun setUserLoggedIn() = viewModelScope.launch{
        dataStoreRepository.setUserLoggedIn(true)
    }

    fun setUserBoardingViewed() = viewModelScope.launch {
        dataStoreRepository.setBoardingViewed(true)
    }
}