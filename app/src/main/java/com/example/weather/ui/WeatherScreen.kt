package com.example.weather.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.weather.data.WeatherResponse

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherScreen(viewModel: WeatherViewModel) {
    val state by viewModel.uiState.collectAsState()
    var city by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedTextField(
            value = city,
            onValueChange = { city = it },
            label = { Text("City name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = { viewModel.searchCity(city) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Search")
        }

        Spacer(modifier = Modifier.height(16.dp))

        when (state) {
            is WeatherUiState.Idle -> Text("Enter a city and press Search")
            is WeatherUiState.Loading -> CircularProgressIndicator()
            is WeatherUiState.Error -> Text("Error: ${(state as WeatherUiState.Error).message}")
            is WeatherUiState.Success -> WeatherCard((state as WeatherUiState.Success).data)
        }
    }
}

@Composable
fun WeatherCard(data: WeatherResponse) {
    Card(modifier = Modifier.fillMaxWidth(), elevation = CardDefaults.cardElevation(6.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = data.name ?: "Unknown location", style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(8.dp))

            val weather = data.weather.firstOrNull()
            Row(verticalAlignment = Alignment.CenterVertically) {
                weather?.icon?.let {
                    val iconUrl = "https://openweathermap.org/img/wn/${it}@2x.png"
                    AsyncImage(model = iconUrl, contentDescription = weather.description, modifier = Modifier.size(64.dp))
                }

                Spacer(modifier = Modifier.width(8.dp))

                Column {
                    Text(text = weather?.main ?: "--", style = MaterialTheme.typography.titleMedium)
                    Text(text = weather?.description ?: "--", style = MaterialTheme.typography.bodyMedium)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(text = "Temp: ${data.main?.temp?.toString() ?: "--"} °C", style = MaterialTheme.typography.bodyMedium)
            Text(text = "Feels like: ${data.main?.feels_like?.toString() ?: "--"} °C", style = MaterialTheme.typography.bodyMedium)
            Text(text = "Humidity: ${data.main?.humidity?.toString() ?: "--"}%", style = MaterialTheme.typography.bodyMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Wind: ${data.wind?.speed?.toString() ?: "--"} m/s", style = MaterialTheme.typography.bodyMedium)
        }
    }
}
