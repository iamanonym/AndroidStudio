package com.example.flightsearch.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.flightsearch.FlightSearchApplication
import com.example.flightsearch.data.Airport
import com.example.flightsearch.data.AirportDao
import com.example.flightsearch.data.Favorite
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf

class FlightSearchViewModel(private val dao: AirportDao) : ViewModel() {
    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    private val _selectedAirport = MutableStateFlow<Airport?>(null)
    val selectedAirport = _selectedAirport.asStateFlow()

    val suggestions: Flow<List<Airport>> = _searchQuery.flatMapLatest { query ->
        if (query.isBlank()) {
            flowOf(emptyList())
        } else {
            dao.searchAirports(query)
        }
    }

    val flightsFromSelected: Flow<List<Airport>> = _selectedAirport.flatMapLatest { airport ->
        if (airport == null) {
            flowOf(emptyList())
        } else {
            dao.getFlightsFromAirport(airport.iataCode)
        }
    }

    val favorites: Flow<List<Favorite>> = dao.getFavorites()

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
        if (query.isEmpty()) {
            _selectedAirport.value = null
        }
    }

    fun selectAirport(airport: Airport) {
        _selectedAirport.value = airport
    }

    fun clearSelection() {
        _selectedAirport.value = null
        _searchQuery.value = ""
    }

    suspend fun toggleFavorite(departureCode: String, destinationCode: String) {
        val isCurrentlyFavorite = dao.isFavorite(departureCode, destinationCode) > 0
        if (isCurrentlyFavorite) {
            dao.removeFavorite(departureCode, destinationCode)
        } else {
            dao.insertFavorite(Favorite(departureCode = departureCode, destinationCode = destinationCode))
        }
    }
}

object FlightSearchViewModelProvider {
    val factory : ViewModelProvider.Factory = viewModelFactory {
        initializer {
            val application = (this[APPLICATION_KEY] as FlightSearchApplication)
            FlightSearchViewModel(application.database.airportDao())
        }
    }
}