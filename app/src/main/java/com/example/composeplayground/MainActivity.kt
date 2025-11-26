package com.example.composeplayground

import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.serialization.Serializable
import android.hardware.SensorManager
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.text.style.TextAlign

@Serializable
object Route1
@Serializable
object Route2
@Serializable
object Route3

class MainActivity : ComponentActivity(), SensorEventListener {
    private var accelerometerVals = mutableStateListOf(0.0f, 0.0f, 0.0f)
    private var brightness = mutableFloatStateOf(0.0f)
    private var steps = mutableFloatStateOf(0.0f)
    private lateinit var sensorManager : SensorManager

    override fun onCreate(savedInstanceState: Bundle?) {
//        val splashscreen = installSplashScreen()
//        var keepSplashScreen = false
        super.onCreate(savedInstanceState)
//        splashscreen.setKeepOnScreenCondition { keepSplashScreen }
//        lifecycleScope.launch {
//            delay(100)
//            keepSplashScreen = false
//        }

        sensorManager = getSystemService(SENSOR_SERVICE) as SensorManager
        sensorManager.registerListener(this, sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER), 100000)
        sensorManager.registerListener(this, sensorManager.getDefaultSensor(Sensor.TYPE_LIGHT), 100000)
        sensorManager.registerListener(this, sensorManager.getDefaultSensor(Sensor.TYPE_STEP_COUNTER), 100000)

        setContent {
            val navCtl = rememberNavController()
            MaterialTheme(
                colorScheme = if(isSystemInDarkTheme()) darkColorScheme() else lightColorScheme(),
            ){
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                            Button(onClick = {navCtl.navigate(Route1)}) { Text("Accelerometer") }
                            Button(onClick = {navCtl.navigate(Route2)}) { Text("Brightness") }
                            Button(onClick = {navCtl.navigate(Route3)}) { Text("Step Counter") }
                        }
                    }
                )
                {padding ->
                    NavHost(navCtl, startDestination = Route1,
                        modifier = Modifier.padding(padding)){
                        composable<Route1>{
                            Screen1()
                        }
                        composable<Route2>{
                            Screen2()
                        }
                        composable<Route3>{
                            Screen3()
                        }
                    }
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        listOf(Sensor.TYPE_ACCELEROMETER, Sensor.TYPE_LIGHT, Sensor.TYPE_STEP_COUNTER).forEach {
            sensorManager.registerListener(this, sensorManager.getDefaultSensor(it), 100000)
        }
    }

    override fun onPause() {
        super.onPause()
        sensorManager.unregisterListener(this)
    }

    @Composable
    fun Screen1() {
        Column(
            Modifier
                .fillMaxSize()
                .background(Color.Red)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center)
        {
            Text(text = accelerometerVals[0].toString())
            Text(text = accelerometerVals[1].toString())
            Text(text = accelerometerVals[2].toString())

        }
    }
    @Composable
    fun Screen2() {
        Text(text = brightness.floatValue.toString(), modifier = Modifier.fillMaxSize().wrapContentHeight(), textAlign = TextAlign.Center)
    }
    @Composable
    fun Screen3() {
        Text(text = steps.floatValue.toString(), modifier = Modifier.fillMaxSize().wrapContentHeight(), textAlign = TextAlign.Center)
    }


    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {
    }

    override fun onSensorChanged(event: SensorEvent?) {
        if (event != null) {
//            Log.d("mySensorLog", "event: ${event.sensor.type}, ${event.sensor.name}")
            when (event.sensor.type){
                Sensor.TYPE_ACCELEROMETER -> {
                    val v = event.values
                    accelerometerVals[0] = v[0]
                    accelerometerVals[1] = v[1]
                    accelerometerVals[2] = v[2]
                }

                Sensor.TYPE_LIGHT -> {
                    brightness.floatValue = event.values[0]
                }

                Sensor.TYPE_STEP_COUNTER -> {
                    steps.floatValue = event.values[0]
                }
            }
        }
    }
}
