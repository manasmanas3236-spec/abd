package com.example.data.dao

import androidx.room.*
import com.example.data.models.EventBooking
import com.example.data.models.CustomerReview
import com.example.data.models.RegisteredUser
import kotlinx.coroutines.flow.Flow

@Dao
interface EventDao {
    // Bookings
    @Query("SELECT * FROM event_bookings ORDER BY timestamp DESC")
    fun getAllBookings(): Flow<List<EventBooking>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBooking(booking: EventBooking): Long

    @Query("DELETE FROM event_bookings WHERE id = :id")
    suspend fun deleteBookingById(id: Int)

    // Reviews
    @Query("SELECT * FROM customer_reviews ORDER BY timestamp DESC")
    fun getAllReviews(): Flow<List<CustomerReview>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReview(review: CustomerReview): Long

    @Query("DELETE FROM customer_reviews WHERE id = :id")
    suspend fun deleteReviewById(id: Int)

    // Registered Users
    @Query("SELECT * FROM registered_users ORDER BY timestamp DESC")
    fun getAllRegisteredUsers(): Flow<List<RegisteredUser>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRegisteredUser(user: RegisteredUser): Long

    @Query("DELETE FROM registered_users WHERE id = :id")
    suspend fun deleteRegisteredUserById(id: Int)
}
