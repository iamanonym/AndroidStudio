package com.example.flightsearch.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.flightsearch.data.Airport
import com.example.flightsearch.data.Favorite
import kotlinx.coroutines.launch

@Composable
fun FlightSearchScreen(
    viewModel: FlightSearchViewModel = viewModel(factory = FlightSearchViewModelProvider.factory)
) {
    val searchQuery by viewModel.searchQuery.collectAsState()
    val selectedAirport by viewModel.selectedAirport.collectAsState()
    val suggestions by viewModel.suggestions.collectAsState(initial = emptyList())
    val flights by viewModel.flightsFromSelected.collectAsState(initial = emptyList())
    val favorites by viewModel.favorites.collectAsState(initial = emptyList())

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = { FlightSearchTopAppBar(title = "Flight Search") }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { viewModel.onSearchQueryChanged(it) },
                    label = { Text("Enter airport name or code") },
                    modifier = Modifier.fillMaxWidth(),
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { viewModel.clearSelection() }) {
                                Icon(Icons.Default.Close, contentDescription = "Clear")
                            }
                        }
                    }
                )

                if (suggestions.isNotEmpty() && selectedAirport == null) {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = 200.dp)
                            .background(Color.White)
                            .border(1.dp, Color.Gray)
                            .padding(horizontal = 16.dp)
                    ) {
                        items(suggestions) { airport ->
                            Text(
                                text = "${airport.iataCode} - ${airport.name}",
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { viewModel.selectAirport(airport) }
                                    .padding(vertical = 8.dp)
                            )
                        }
                    }
                }

                LazyColumn(
                    modifier = Modifier.fillMaxSize()
                ) {
                    when {
                        selectedAirport != null -> {
                            items(flights) { flight ->
                                FlightItem(
                                    departureAirport = selectedAirport!!,
                                    destinationAirport = flight,
                                    isFavorite = favorites.any { it.departureCode == selectedAirport!!.iataCode && it.destinationCode == flight.iataCode },
                                    onFavoriteClick = { departureCode, destinationCode ->
                                        viewModel.toggleFavorite(departureCode, destinationCode)
                                    }
                                )
                            }
                        }
                        searchQuery.isEmpty() -> {
                            items(favorites) { favorite ->
                                FavoriteItem(favorite = favorite)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun FlightItem(
    departureAirport: Airport,
    destinationAirport: Airport,
    isFavorite: Boolean,
    onFavoriteClick: suspend (String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    val coroutineScope = rememberCoroutineScope()

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .background(Color.LightGray, RoundedCornerShape(8.dp))
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = "DEPART: ${departureAirport.iataCode} - ${departureAirport.name}",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "ARRIVE: ${destinationAirport.iataCode} - ${destinationAirport.name}",
                style = MaterialTheme.typography.bodyMedium
            )
        }

        IconButton(
            onClick = {
                coroutineScope.launch {
                    onFavoriteClick(departureAirport.iataCode, destinationAirport.iataCode)
                }
            }
        ) {
            Icon(
                Icons.Default.Star,
                contentDescription = null,
                tint = if (isFavorite) Color.Yellow else Color.DarkGray
            )
        }
    }
}

@Composable
fun FavoriteItem(
    favorite: Favorite,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .background(Color.LightGray, RoundedCornerShape(8.dp))
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            Icons.Default.Star,
            contentDescription = null,
            tint = Color.Yellow,
            modifier = Modifier.padding(end = 8.dp)
        )

        Text(
            text = "${favorite.departureCode} → ${favorite.destinationCode}",
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FlightSearchTopAppBar(
    title: String,
    modifier: Modifier = Modifier
) {
    TopAppBar(
        title = { Text(title) },
        colors = TopAppBarDefaults.largeTopAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary
        )
    )
}