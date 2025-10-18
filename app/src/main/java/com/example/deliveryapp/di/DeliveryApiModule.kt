package com.example.deliveryapp.di

import com.example.deliveryapp.data.DeliveryApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class DeliveryApiModule {

    @Provides
    @Singleton
    fun provideApi(): DeliveryApi{
        return Retrofit.Builder()
            .baseUrl("https://localhost:7250/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(DeliveryApi::class.java)
    }
}