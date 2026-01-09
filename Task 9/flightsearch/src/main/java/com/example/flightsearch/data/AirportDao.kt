package com.example.flightsearch.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface AirportDao {
    @Query("""
        SELECT * FROM airport 
        WHERE iata_code LIKE '%' || :query || '%' 
           OR name LIKE '%' || :query || '%'
        ORDER BY passengers DESC
    """)
    fun searchAirports(query: String): Flow<List<Airport>>

    @Query("""
        SELECT * FROM airport 
        WHERE iata_code != :departureCode
        ORDER BY passengers DESC
    """)
    fun getFlightsFromAirport(departureCode: String): Flow<List<Airport>>

    @Query("SELECT * FROM favorite")
    fun getFavorites(): Flow<List<Favorite>>

    @Insert
    suspend fun insertFavorite(favorite: Favorite)

    @Query("DELETE FROM favorite WHERE departure_code = :departureCode AND destination_code = :destinationCode")
    suspend fun removeFavorite(departureCode: String, destinationCode: String)

    @Query("SELECT COUNT(*) FROM favorite WHERE departure_code = :departureCode AND destination_code = :destinationCode")
    suspend fun isFavorite(departureCode: String, destinationCode: String): Int
}