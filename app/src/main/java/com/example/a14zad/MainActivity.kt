package com.example.a14zad

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.a14zad.ui.theme._14zadTheme

class MainActivity : ComponentActivity() {

    private lateinit var sensorManager: SensorManager
    private var rotationVectorListener: SensorEventListener? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager

        setContent {
            _14zadTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color.Black // тёмная тема по заданию
                ) {
                    CompassScreen(
                        sensorManager = sensorManager,
                        onRegisterListener = { listener ->
                            rotationVectorListener = listener
                        },
                        onUnregisterListener = {
                            rotationVectorListener?.let {
                                sensorManager.unregisterListener(it)
                            }
                            rotationVectorListener = null
                        }
                    )
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        // регистрация будет внутри Composable через LaunchedEffect / remember
    }

    override fun onPause() {
        super.onPause()
        rotationVectorListener?.let {
            sensorManager.unregisterListener(it)
        }
        rotationVectorListener = null
    }
}