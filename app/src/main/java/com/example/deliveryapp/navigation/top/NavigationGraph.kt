package com.example.deliveryapp.navigation.top

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.deliveryapp.domain.NavigationViewmodel
import com.example.deliveryapp.presentation.MainScreen
import com.example.deliveryapp.presentation.SplashScreen
import com.example.deliveryapp.presentation.boarding.BoardingFirst
import com.example.deliveryapp.presentation.boarding.BoardingSecond
import com.example.deliveryapp.presentation.registration.LoginScreen
import com.example.deliveryapp.presentation.registration.RegisterScreen
import androidx.compose.runtime.collectAsState

@Composable
fun NavigationGraph(
    navigationViewmodel: NavigationViewmodel = hiltViewModel(),
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()

    fun navigatePop(destination: TopDestination, pop: TopDestination){
        navController.navigate(destination){
            popUpTo(pop){inclusive = true}
        }
    }

    val destination = navigationViewmodel.navigationState.collectAsState()

    NavHost(
        navController = navController,
        startDestination = SplashScreen
    ){
        composable<SplashScreen> {
            SplashScreen(
                navigate = {navigatePop(destination.value, SplashScreen)}
            )

            Log.d("fad", destination.value.toString())
        }

        composable<OnBoardingFirst> {
            BoardingFirst(
                navigateToNext = {navigatePop(OnBoardingSecond, OnBoardingFirst)}
            )
        }

        composable<OnBoardingSecond> {
            BoardingSecond(
                onSkipAuth = {
                    navigatePop(MainScreen, OnBoardingSecond)
                    navigationViewmodel.setUserSkipped()
                             },
                onSignUp = {navigatePop(SignUpScreen, OnBoardingSecond)},
                onSignIn = {navigatePop(SignInScreen, OnBoardingSecond)},
                navigateToPrevious = {navigatePop(OnBoardingFirst, OnBoardingSecond)}
            )
            navigationViewmodel.setUserBoardingViewed()
        }

        composable<SignInScreen> {
            LoginScreen(
                onLogin = {
                    navigationViewmodel.setUserLoggedIn()
                }
            )
        }

        composable<SignUpScreen> {
            RegisterScreen(
                onRegister = {
                    navigationViewmodel.setUserLoggedIn()
                },
                onCancel = {navigatePop(SignInScreen, SignUpScreen)}
            )
        }

        composable<MainScreen> {
            MainScreen()
        }

    }
}