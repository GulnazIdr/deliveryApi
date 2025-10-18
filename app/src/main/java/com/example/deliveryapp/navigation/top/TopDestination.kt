package com.example.deliveryapp.navigation.top

import kotlinx.serialization.Serializable

interface TopDestination

@Serializable
object MainScreen: TopDestination

@Serializable
object OnBoardingFirst: TopDestination

@Serializable
object OnBoardingSecond: TopDestination

@Serializable
object SplashScreen: TopDestination

@Serializable
object SignInScreen: TopDestination

@Serializable
object SignUpScreen: TopDestination