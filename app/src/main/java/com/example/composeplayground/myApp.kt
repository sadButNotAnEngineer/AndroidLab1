package com.example.composeplayground

import android.app.Application
import android.hardware.SensorManager
import android.util.Log


class MyApp: Application() {
    override fun onCreate() {
        super.onCreate()
        val sensorManager = getSystemService(SENSOR_SERVICE) as SensorManager
        sensorManager.getSensorList(-1).forEach {
//            if (it.name.contains("knuckle"))
                Log.d("AvailableSensor","${it.name}, ${it.type}, ${it.id}")
        }
    }
}