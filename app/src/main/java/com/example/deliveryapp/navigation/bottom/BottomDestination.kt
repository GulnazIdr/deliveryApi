package com.example.deliveryapp.navigation.bottom

import kotlinx.serialization.Serializable

interface BottomDestination

@Serializable
object Home: BottomDestination

@Serializable
object Cart: BottomDestination

@Serializable
object Account: BottomDestination

@Serializable
object Time: BottomDestination