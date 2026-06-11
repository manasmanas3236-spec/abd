package com.example.ui.viewmodel

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.database.EventDatabase
import com.example.data.models.EventBooking
import com.example.data.models.CustomerReview
import com.example.data.models.RegisteredUser
import com.example.data.repository.EventRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class TigerEventsViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: EventRepository

    val allBookings: StateFlow<List<EventBooking>>
    val allReviews: StateFlow<List<CustomerReview>>
    val allRegisteredUsers: StateFlow<List<RegisteredUser>>

    // Session State
    val currentUserSession = MutableStateFlow<RegisteredUser?>(null)

    // Booking form / Calculator states
    var calcCustomerName = MutableStateFlow("")
    var calcCustomerPhone = MutableStateFlow("")
    var calcLocation = MutableStateFlow("")
    var calcEventType = MutableStateFlow("Marriage")
    var calcEventDate = MutableStateFlow("")
    var calcSelectedDecors = MutableStateFlow(setOf<String>())
    var calcDurationHours = MutableStateFlow(12)
    var calcExtensionHours = MutableStateFlow(0)
    var calcVehicleProvidedByCustomer = MutableStateFlow(false)
    var calcVehicleWaitingHours = MutableStateFlow(0)
    var calcMakeupOption = MutableStateFlow("None")

    // Dynamic quote results
    val calculatedLabor = calcSelectedDecors.map { d ->
        val catCount = d.size
        // Base is 3000, 1500 per additional decoration category
        if (catCount <= 1) 3000.0 else 3000.0 + (catCount - 1) * 1500.0
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 3000.0)

    val calculatedExtension = calcExtensionHours.map { hr ->
        hr * 500.0 // strictly 500 Rupees extra per hour
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    val calculatedVehicleWaiting = calcVehicleWaitingHours.map { hr ->
        hr * 200.0 // strictly 200 Rupees per hour waiting charge
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    val calculatedMakeup = calcMakeupOption.map { option ->
        val service = com.example.ui.utils.EventData.makeupServices.find { it.name == option }
        service?.tigerPrice ?: 0.0
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    val calculatedTotal = combine(
        calculatedLabor,
        calculatedExtension,
        calculatedVehicleWaiting,
        calculatedMakeup,
        calcVehicleProvidedByCustomer
    ) { labor, ext, wait, makeup, customerVehicle ->
        val baseFreight = if (!customerVehicle) 1500.0 else 0.0
        labor + ext + wait + makeup + baseFreight
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 3000.0)

    // Scanner / Search states
    var searchQuoteQuery = MutableStateFlow("")
    var scannedCodeResult = MutableStateFlow<EventBooking?>(null)

    // Reminders & Search logs mapping
    val recentSearches = MutableStateFlow<List<SearchReminder>>(emptyList())
    val recentDrafts = MutableStateFlow<List<DraftReminder>>(emptyList())

    fun appendSearchReminder(query: String) {
        val trimmed = query.trim()
        if (trimmed.isEmpty()) return
        val current = recentSearches.value.toMutableList()
        current.removeAll { it.query.equals(trimmed, ignoreCase = true) }
        current.add(0, SearchReminder(query = trimmed))
        if (current.size > 8) {
            current.removeAt(current.lastIndex)
        }
        recentSearches.value = current
    }

    fun saveCurrentAsDraft() {
        val draft = DraftReminder(
            customerName = calcCustomerName.value.trim(),
            customerPhone = calcCustomerPhone.value.trim(),
            eventType = calcEventType.value,
            eventDate = calcEventDate.value.trim(),
            location = calcLocation.value.trim(),
            decors = calcSelectedDecors.value,
            makeupOption = calcMakeupOption.value,
            totalAmount = calculatedTotal.value
        )
        val current = recentDrafts.value.toMutableList()
        current.removeAll { it.customerPhone == draft.customerPhone && it.customerName == draft.customerName && it.eventType == draft.eventType && it.eventDate == draft.eventDate }
        current.add(0, draft)
        if (current.size > 8) {
            current.removeAt(current.lastIndex)
        }
        recentDrafts.value = current
    }

    fun deleteSearchReminder(id: String) {
        recentSearches.value = recentSearches.value.filter { it.id != id }
    }

    fun deleteDraftReminder(id: String) {
        recentDrafts.value = recentDrafts.value.filter { it.id != id }
    }

    fun restoreDraft(draft: DraftReminder) {
        calcCustomerName.value = draft.customerName
        calcCustomerPhone.value = draft.customerPhone
        calcEventType.value = draft.eventType
        calcEventDate.value = draft.eventDate
        calcLocation.value = draft.location
        calcSelectedDecors.value = draft.decors
        calcMakeupOption.value = draft.makeupOption
    }

    // Active Gallery Filter
    var selectedCategoryFilter = MutableStateFlow("All")

    init {
        val database = EventDatabase.getDatabase(application)
        repository = EventRepository(database.eventDao())

        allBookings = repository.allBookings
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

        allReviews = repository.allReviews
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

        allRegisteredUsers = repository.allRegisteredUsers
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

        // Load existing session from SharedPreferences if any
        val sharedPrefs = application.getSharedPreferences("tiger_session_prefs", android.content.Context.MODE_PRIVATE)
        val savedName = sharedPrefs.getString("user_name", null)
        val savedPhone = sharedPrefs.getString("user_phone", null)
        val savedEmail = sharedPrefs.getString("user_email", null)
        val savedLoc = sharedPrefs.getString("user_location", null)
        if (savedName != null && savedPhone != null) {
            currentUserSession.value = RegisteredUser(
                name = savedName,
                phone = savedPhone,
                email = savedEmail ?: "",
                location = savedLoc ?: "",
                registrationDate = "Loaded"
            )
            // also pre-fill the calculator with their registered name & phone
            calcCustomerName.value = savedName
            calcCustomerPhone.value = savedPhone
            calcLocation.value = savedLoc ?: ""
        }

        // Auto prepopulate
        viewModelScope.launch {
            try {
                repository.prepopulateReviewsIfEmpty()
            } catch (e: Exception) {
                Log.e("TigerEventsViewModel", "Failed to prepopulate: ${e.message}")
            }
        }
    }

    fun registerAndLoginUser(name: String, email: String, phone: String, location: String, onFinished: () -> Unit) {
        viewModelScope.launch {
            val user = RegisteredUser(
                name = name.trim(),
                email = email.trim(),
                phone = phone.trim(),
                location = location.trim(),
                registrationDate = java.text.SimpleDateFormat("dd MMM yyyy", java.util.Locale.getDefault()).format(java.util.Date())
            )
            repository.insertRegisteredUser(user)
            currentUserSession.value = user
            
            // Save to shared preference session
            val sharedPrefs = getApplication<Application>().getSharedPreferences("tiger_session_prefs", android.content.Context.MODE_PRIVATE)
            sharedPrefs.edit()
                .putString("user_name", user.name)
                .putString("user_phone", user.phone)
                .putString("user_email", user.email)
                .putString("user_location", user.location)
                .apply()

            // Prepopulate calculator fields for convenience
            calcCustomerName.value = user.name
            calcCustomerPhone.value = user.phone
            calcLocation.value = user.location
            onFinished()
        }
    }

    fun logoutUser() {
        currentUserSession.value = null
        val sharedPrefs = getApplication<Application>().getSharedPreferences("tiger_session_prefs", android.content.Context.MODE_PRIVATE)
        sharedPrefs.edit().clear().apply()
    }

    fun deleteRegisteredUser(userId: Int) {
        viewModelScope.launch {
            repository.deleteRegisteredUser(userId)
        }
    }

    // Perform Booking submission & return success result
    fun submitBooking(onSuccess: (EventBooking) -> Unit, onError: (String) -> Unit) {
        val name = calcCustomerName.value.trim()
        val phone = calcCustomerPhone.value.trim()
        val loc = calcLocation.value.trim()
        val date = calcEventDate.value.trim()

        if (name.isEmpty() || phone.isEmpty() || loc.isEmpty() || date.isEmpty()) {
            onError("Please fill in Name, Phone, Location and Date.")
            return
        }

        if (calcSelectedDecors.value.isEmpty() && calcMakeupOption.value == "None") {
            onError("Please select at least one decoration decor or a makeup styling option.")
            return
        }

        viewModelScope.launch {
            val finalBooking = EventBooking(
                customerName = name,
                customerPhone = phone,
                eventType = calcEventType.value,
                eventDate = date,
                location = loc,
                durationHours = calcDurationHours.value,
                extensionHours = calcExtensionHours.value,
                vehicleProvidedByCustomer = calcVehicleProvidedByCustomer.value,
                vehicleWaitingHours = calcVehicleWaitingHours.value,
                makeupOption = calcMakeupOption.value,
                selectedDecors = calcSelectedDecors.value.joinToString(", "),
                laborCharge = calculatedLabor.value,
                extensionCharge = calculatedExtension.value,
                vehicleWaitingCharge = calculatedVehicleWaiting.value,
                makeupCharge = calculatedMakeup.value,
                totalQuoteAmount = calculatedTotal.value
            )

            try {
                val quoteId = repository.insertBooking(finalBooking)
                val insertedWithId = finalBooking.copy(id = quoteId.toInt())
                onSuccess(insertedWithId)
            } catch (e: Exception) {
                onError("Database error: ${e.localizedMessage}")
            }
        }
    }

    // Add Review
    fun submitReview(
        customerName: String,
        category: String,
        rating: Int,
        text: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        if (customerName.trim().isEmpty() || text.trim().isEmpty()) {
            onError("Please fill in your name and review text.")
            return
        }

        viewModelScope.launch {
            val newReview = CustomerReview(
                customerName = customerName.trim(),
                eventCategory = category,
                rating = rating,
                reviewText = text.trim(),
                reviewDate = "Today"
            )
            try {
                repository.insertReview(newReview)
                onSuccess()
            } catch (e: Exception) {
                onError("Database error: ${e.localizedMessage}")
            }
        }
    }

    fun deleteBooking(id: Int) {
        viewModelScope.launch {
            repository.deleteBooking(id)
        }
    }

    fun searchAndUpdateScannedQuote(query: String) {
        val trimmed = query.trim()
        if (trimmed.isEmpty()) {
            scannedCodeResult.value = null
            return
        }
        // Save to search log reminders
        appendSearchReminder(trimmed)
        val bookingList = allBookings.value
        val found = bookingList.firstOrNull {
            it.customerPhone.contains(trimmed, ignoreCase = true) ||
            it.customerName.contains(trimmed, ignoreCase = true) ||
            "TIGER-${it.id}".equals(trimmed, ignoreCase = true) ||
            it.id.toString() == trimmed
        }
        scannedCodeResult.value = found
    }

    // Reset Calculator Form
    fun clearForm() {
        calcCustomerName.value = ""
        calcCustomerPhone.value = ""
        calcLocation.value = ""
        calcEventType.value = "Marriage"
        calcEventDate.value = ""
        calcSelectedDecors.value = emptySet()
        calcDurationHours.value = 12
        calcExtensionHours.value = 0
        calcVehicleProvidedByCustomer.value = false
        calcVehicleWaitingHours.value = 0
        calcMakeupOption.value = "None"
        scannedCodeResult.value = null
    }
}

data class SearchReminder(
    val id: String = java.util.UUID.randomUUID().toString(),
    val query: String,
    val timestamp: Long = System.currentTimeMillis()
)

data class DraftReminder(
    val id: String = java.util.UUID.randomUUID().toString(),
    val customerName: String,
    val customerPhone: String,
    val eventType: String,
    val eventDate: String,
    val location: String,
    val decors: Set<String>,
    val makeupOption: String,
    val totalAmount: Double,
    val timestamp: Long = System.currentTimeMillis()
)

