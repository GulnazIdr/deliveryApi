package com.example.deliveryapp.di

import com.example.deliveryapp.data.DeliveryApi
import com.example.deliveryapp.data.DeliveryRepoImpl
import com.example.deliveryapp.domain.DeliveryRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class DeliveryRepoModule {

    @Provides
    @Singleton
    fun provideDeliveryRepo(api: DeliveryApi): DeliveryRepository{
        return DeliveryRepoImpl(api)
    }
}