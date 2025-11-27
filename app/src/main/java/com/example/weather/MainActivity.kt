package com.example.weather

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.weather.network.NetworkModule
import com.example.weather.repository.WeatherRepository
import com.example.weather.ui.WeatherScreen
import com.example.weather.ui.WeatherViewModel

class MainActivity : ComponentActivity() {

    class WeatherViewModelFactory(
        private val repo: WeatherRepository,
        private val apiKey: String
    ) : ViewModelProvider.Factory {

        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(WeatherViewModel::class.java)) {
                @Suppress("UNCHECKED_CAST")
                return WeatherViewModel(repo, apiKey) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val repo = WeatherRepository(NetworkModule.openWeatherApi)
        val apiKey = BuildConfig.OPENWEATHER_API_KEY

        val factory = WeatherViewModelFactory(repo, apiKey)
        val viewModel: WeatherViewModel by viewModels { factory }

        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    WeatherScreen(viewModel)
                }
            }
        }
    }
}
