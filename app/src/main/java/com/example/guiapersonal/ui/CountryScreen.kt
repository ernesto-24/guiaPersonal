package com.example.guiapersonal.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage
import com.example.guiapersonal.data.model.Country
import com.example.guiapersonal.data.model.CountryWithWeather
import com.example.guiapersonal.data.model.Weather
import com.example.guiapersonal.ui.theme.GuiaPersonalTheme
import java.text.NumberFormat

// Pantalla "con estado": conecta el ViewModel con la UI.
@Composable
fun CountryScreen(
    modifier: Modifier = Modifier,
    viewModel: CountryViewModel = viewModel()
) {
    // Observa el StateFlow; se pausa solo cuando la app está en segundo plano.
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    CountryContent(
        uiState = uiState,
        onSearch = viewModel::search,
        modifier = modifier
    )
}

// Pantalla "sin estado": solo dibuja lo que recibe. Fácil de previsualizar.
@Composable
fun CountryContent(
    uiState: CountryUiState,
    onSearch: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    // El texto del buscador es estado de UI puro: vive acá, no en el ViewModel.
    var query by rememberSaveable { mutableStateOf("") }
    val focusManager = LocalFocusManager.current

    fun submit() {
        focusManager.clearFocus()
        onSearch(query)
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                label = { Text("País") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(onSearch = { submit() }),
                modifier = Modifier.weight(1f)
            )
            Button(
                onClick = { submit() },
                enabled = uiState !is CountryUiState.Loading
            ) {
                Text("Buscar")
            }
        }

        // Un `when` sobre la sealed interface: el compilador obliga a cubrir los 4 casos.
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            when (uiState) {
                CountryUiState.Idle -> Text(
                    "Buscá un país para ver su clima",
                    style = MaterialTheme.typography.bodyLarge
                )
                CountryUiState.Loading -> CircularProgressIndicator()
                is CountryUiState.Error -> Text(
                    uiState.message,
                    color = MaterialTheme.colorScheme.error
                )
                is CountryUiState.Success -> CountryCard(
                    data = uiState.data,
                    modifier = Modifier.align(Alignment.TopCenter)
                )
            }
        }
    }
}

@Composable
private fun CountryCard(data: CountryWithWeather, modifier: Modifier = Modifier) {
    val (country, weather) = data

    Card(modifier = modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            AsyncImage(
                model = country.flagUrl,
                contentDescription = "Bandera de ${country.name}",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(3f / 2f)
                    .clip(RoundedCornerShape(8.dp))
            )
            Spacer(Modifier.height(12.dp))
            Text(country.name, style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.height(8.dp))
            InfoRow("Población", NumberFormat.getIntegerInstance().format(country.population))
            // Las coordenadas son el centro geográfico del país (no la capital).
            InfoRow("La temperatura en el centro de ${country.name} es:", "${weather.temperature} °C")
            InfoRow("Viento", "${weather.windSpeed} km/h")
        }
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
        Text(value, style = MaterialTheme.typography.bodyLarge)
    }
}

@Preview(showBackground = true)
@Composable
private fun CountryContentPreview() {
    GuiaPersonalTheme {
        CountryContent(
            uiState = CountryUiState.Success(
                CountryWithWeather(
                    country = Country("Argentina", 45_376_763, "", -34.0, -64.0),
                    weather = Weather(temperature = 22.5, windSpeed = 12.3)
                )
            ),
            onSearch = {}
        )
    }
}
