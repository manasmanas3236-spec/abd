package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.animation.*
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ElectricBolt
import androidx.compose.material.icons.filled.PhotoAlbum
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.ZoomIn
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.ui.theme.*
import com.example.ui.utils.EventPhoto
import com.example.ui.utils.EventData
import com.example.ui.utils.getDynamicTags
import androidx.compose.material.icons.filled.Search

data class BangaloreMarketEvent(
    val title: String,
    val location: String,
    val area: String,
    val status: String,
    val statusColor: Color,
    val description: String,
    val materialTrend: String,
    val crowdSource: String
)

val bangaloreMarketEvents = listOf(
    BangaloreMarketEvent(
        title = "Grand Jasmine & Marigold Bulk Auction",
        location = "K.R. Flower Market (Chamarajpet)",
        area = "K.R. Market",
        status = "LIVE BIDDING (4 AM - 9:30 AM)",
        statusColor = Color(0xFF4CAF50),
        description = "High arrival rates of white jasmines and yellow marigold buttons from farms surrounding Bangalore. Prices are highly competitive today.",
        materialTrend = "🔥 Jasmine cords at ₹180-220/kg",
        crowdSource = "Heavy buyer density"
    ),
    BangaloreMarketEvent(
        title = "Royal Wedding Decor & Stage Expo",
        location = "Palace Grounds (Kings Court, Sadashivanagar)",
        area = "Palace Grounds",
        status = "OPEN DAILY (10 AM - 8 PM)",
        statusColor = Color(0xFFFFD700),
        description = "A massive showcase of upcoming wedding themes. Highly trending setups include double-joint wisteria domes and geometric brass arches.",
        materialTrend = "🔥 Cascading Wisteria & Crystal Chandeliers",
        crowdSource = "Wedding Planners & Couples"
    ),
    BangaloreMarketEvent(
        title = "Sampige Road Festive Floral Canopy Bazaar",
        location = "Sampige Road Market (Malleswaram)",
        area = "Malleswaram",
        status = "SHOPS DECORATING",
        statusColor = Color(0xFFFF9800),
        description = "Local florists are demonstrating custom house warming door garlands. Great place to pick fresh mango braids and banana trunk supports.",
        materialTrend = "🔥 Mango Leaves & Marigold Strings",
        crowdSource = "High local household walk-ins"
    ),
    BangaloreMarketEvent(
        title = "Lalbagh Mid-Year Flower Festival Show",
        location = "Lalbagh Botanical Gardens (Glass House)",
        area = "Basavanagudi",
        status = "HAPPENING JUN 15 - 22",
        statusColor = Color(0xFFFFD700),
        description = "Artisans are building giant floral replicas of historical temples using over 3 lakh local roses, white carnations, and orchids.",
        materialTrend = "🔥 Dutch Roses, Orchids & Dahlias",
        crowdSource = "Tourists & Decor Enthusiasts"
    ),
    BangaloreMarketEvent(
        title = "Neon & Shimmer Sangeet Stage Expo",
        location = "Commercial Street Bazaar (Shivajinagar)",
        area = "Commercial Street",
        status = "EVENING LIVE FEED",
        statusColor = Color(0xFFD06BFF),
        description = "Showrooms displaying custom-built Sanskrit scripture neon signs ('Shree Ganeshay Namah', 'Shubha Vivah') paired with copper fairy canopies.",
        materialTrend = "🔥 Custom Sanskrit Neon lights & Copper threads",
        crowdSource = "Sangeet decorators & families"
    ),
    BangaloreMarketEvent(
        title = "Corporate Gala Stage & Tech Launch Setup",
        location = "Manyata Tech Park & ITPL (Whitefield)",
        area = "Whitefield / ITPL",
        status = "NIGHT OPERATIONS ONLY",
        statusColor = Color.DarkGray,
        description = "Corporate tech conventions adopting premium geometric grass wall backdrops, golden grid cubes, and high-intensity modern focus lamps.",
        materialTrend = "🔥 Emerald Foliage Boards & Gold Grids",
        crowdSource = "MNC Event Managers"
    )
)

@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
@Composable
fun GalleryScreen(
    selectedCategory: String,
    onCategoryChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var activeLightboxPhoto by remember { mutableStateOf<EventPhoto?>(null) }
    var realSitesOnly by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }
    var selectedOccasion by remember { mutableStateOf("All") }
    var selectedSourceMode by remember { mutableStateOf("done_by_us") } // "done_by_us" or "bangalore_market"

    // Tab Filters
    val tabs = listOf("All") + EventData.categories

    // Filtered Photos List
    val filteredPhotos = EventData.photos.filter { photo ->
        // Direct segment filter:
        // "Done By Us" shows completed authentic configurations (isRealSite == true)
        // "Bangalore Market" shows all designs as inspirational market catalogs
        val sourceMatch = if (selectedSourceMode == "done_by_us") photo.isRealSite else true
        
        val categoryMatch = selectedCategory == "All" || photo.category == selectedCategory
        val siteMatch = !realSitesOnly || photo.isRealSite
        
        val occasionMatch = selectedOccasion == "All" || photo.getDynamicTags().contains(selectedOccasion)
        
        val searchMatch = if (searchQuery.trim().isEmpty()) {
            true
        } else {
            val query = searchQuery.lowercase().trim()
            photo.title.lowercase().contains(query) ||
            photo.description.lowercase().contains(query) ||
            photo.category.lowercase().contains(query) ||
            photo.siteName.lowercase().contains(query) ||
            photo.getDynamicTags().any { it.lowercase().contains(query) }
        }
        
        sourceMatch && categoryMatch && siteMatch && occasionMatch && searchMatch
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Transparent)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Elegant top Segmented Control Switcher
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
                    .background(CharcoalDark.copy(alpha = 0.9f), RoundedCornerShape(12.dp))
                    .border(1.dp, GoldPrimary.copy(alpha = 0.2f), RoundedCornerShape(12.dp))
                    .padding(4.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Done by Us button
                val isDoneByUs = selectedSourceMode == "done_by_us"
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .then(
                            if (isDoneByUs) {
                                Modifier.background(
                                    Brush.horizontalGradient(listOf(GoldAccent, GoldPrimary)),
                                    RoundedCornerShape(10.dp)
                                )
                            } else {
                                Modifier.background(Color.Transparent, RoundedCornerShape(10.dp))
                            }
                        )
                        .clickable { selectedSourceMode = "done_by_us" }
                        .padding(vertical = 10.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "🏆",
                            fontSize = 13.sp,
                            modifier = Modifier.padding(end = 6.dp)
                        )
                        Text(
                            text = "DONE BY TIGER",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = if (isDoneByUs) VelvetBlack else TextIvory,
                            letterSpacing = 0.5.sp
                        )
                    }
                }

                // Bangalore Market button
                val isMarket = selectedSourceMode == "bangalore_market"
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .then(
                            if (isMarket) {
                                Modifier.background(
                                    Brush.horizontalGradient(listOf(GoldAccent, GoldPrimary)),
                                    RoundedCornerShape(10.dp)
                                )
                            } else {
                                Modifier.background(Color.Transparent, RoundedCornerShape(10.dp))
                            }
                        )
                        .clickable { selectedSourceMode = "bangalore_market" }
                        .padding(vertical = 10.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "🛒",
                            fontSize = 13.sp,
                            modifier = Modifier.padding(end = 6.dp)
                        )
                        Text(
                            text = "BANGALORE MARKET",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = if (isMarket) VelvetBlack else TextIvory,
                            letterSpacing = 0.5.sp
                        )
                    }
                }
            }

            // Horizontal scrollable Categories bar
            ScrollableTabRow(
                selectedTabIndex = tabs.indexOf(selectedCategory).coerceAtLeast(0),
                edgePadding = 16.dp,
                containerColor = CharcoalDark.copy(alpha = 0.82f),
                contentColor = GoldPrimary,
                indicator = { tabPositions ->
                    if (tabPositions.isNotEmpty()) {
                        val index = tabs.indexOf(selectedCategory).coerceAtLeast(0)
                        TabRowDefaults.SecondaryIndicator(
                            modifier = Modifier.tabIndicatorOffset(tabPositions[index]),
                            color = GoldPrimary
                        )
                    }
                }
            ) {
                tabs.forEach { tab ->
                    Tab(
                        selected = selectedCategory == tab,
                        onClick = { onCategoryChange(tab) },
                        text = {
                            Text(
                                text = tab,
                                fontSize = 12.sp,
                                fontWeight = if (selectedCategory == tab) FontWeight.Bold else FontWeight.Medium
                            )
                        },
                        selectedContentColor = GoldPrimary,
                        unselectedContentColor = TextAsh
                    )
                }
            }

            // 🔍 Interactive Event Search Bar & Ceremony Shortcuts
            Spacer(modifier = Modifier.height(10.dp))
            
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .testTag("gallery_search_input"),
                placeholder = { Text("Search (e.g. roses, balloon, mandap, Whitefield)", color = TextAsh, fontSize = 12.sp) },
                singleLine = true,
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search", tint = GoldPrimary, modifier = Modifier.size(18.dp)) },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { searchQuery = "" }) {
                            Icon(Icons.Default.Close, contentDescription = "Clear", tint = TextAsh, modifier = Modifier.size(18.dp))
                        }
                    }
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = GoldPrimary,
                    unfocusedBorderColor = SlateMedium,
                    focusedContainerColor = CharcoalDark.copy(alpha = 0.5f),
                    unfocusedContainerColor = CharcoalDark.copy(alpha = 0.5f),
                    focusedLabelColor = GoldPrimary,
                    cursorColor = GoldPrimary
                ),
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "EXPLORE BY CEREMONY SYSTEM",
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                color = GoldPrimary,
                modifier = Modifier.padding(horizontal = 16.dp),
                letterSpacing = 1.sp
            )
            
            val occasionsList = listOf("All", "Marriage", "Birthday Party", "Home Renovation", "Stage Functions", "Ganesha Festivals")
            
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp),
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(occasionsList) { occasion ->
                    val isSelected = selectedOccasion == occasion
                    val icon = when (occasion) {
                        "Marriage" -> "💍"
                        "Birthday Party" -> "🎈"
                        "Home Renovation" -> "🏡"
                        "Stage Functions" -> "🎭"
                        "Ganesha Festivals" -> "🪔"
                        else -> "🌟"
                    }
                    val displayText = when (occasion) {
                        "All" -> "All Occasions"
                        else -> occasion
                    }
                    Card(
                        modifier = Modifier
                            .clickable { selectedOccasion = occasion }
                            .testTag("occasion_chip_$occasion"),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isSelected) GoldPrimary else CharcoalDark
                        ),
                        border = BorderStroke(1.dp, if (isSelected) GoldPrimary else SlateMedium.copy(alpha = 0.8f))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(text = icon, fontSize = 12.sp)
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = displayText,
                                fontSize = 10.sp,
                                fontWeight = if (isSelected) FontWeight.ExtraBold else FontWeight.Bold,
                                color = if (isSelected) VelvetBlack else TextIvory
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Live Bangalore Market Event Buzz (Shown only when Bangalore Market option is selected)
            AnimatedVisibility(
                visible = selectedSourceMode == "bangalore_market",
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "🔴",
                                fontSize = 10.sp,
                                modifier = Modifier.padding(end = 5.dp)
                            )
                            Text(
                                text = "BANGALORE MARKET LIVE BROADCAST",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = TigerOrangeLight,
                                letterSpacing = 0.5.sp
                            )
                        }
                        Text(
                            text = "Live Updates",
                            fontSize = 10.sp,
                            color = TextAsh
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(6.dp))
                    
                    LazyRow(
                        modifier = Modifier.fillMaxWidth().testTag("market_live_row"),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        contentPadding = PaddingValues(horizontal = 16.dp)
                    ) {
                        items(bangaloreMarketEvents) { item ->
                            Card(
                                modifier = Modifier
                                    .width(260.dp)
                                    .height(140.dp)
                                    .testTag("market_event_${item.area.replace(" ", "_")}"),
                                shape = RoundedCornerShape(12.dp),
                                colors = CardDefaults.cardColors(containerColor = CharcoalDark.copy(alpha = 0.85f)),
                                border = BorderStroke(1.dp, GoldPrimary.copy(alpha = 0.25f))
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(10.dp),
                                    verticalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(
                                                text = item.area.uppercase(),
                                                fontSize = 8.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = GoldAccent,
                                                modifier = Modifier
                                                    .background(GoldPrimary.copy(alpha = 0.15f), RoundedCornerShape(4.dp))
                                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                                            )
                                            Text(
                                                text = item.status,
                                                fontSize = 8.sp,
                                                fontWeight = FontWeight.ExtraBold,
                                                color = item.statusColor
                                            )
                                        }
                                        
                                        Spacer(modifier = Modifier.height(4.dp))
                                        
                                        Text(
                                            text = item.title,
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = TextIvory,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text(
                                            text = item.description,
                                            fontSize = 9.sp,
                                            color = TextAsh,
                                            maxLines = 2,
                                            overflow = TextOverflow.Ellipsis,
                                            lineHeight = 11.sp
                                        )
                                    }
                                    
                                    Column {
                                        Divider(color = SlateMedium.copy(alpha = 0.25f), thickness = 0.5.dp)
                                        Spacer(modifier = Modifier.height(3.dp))
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(
                                                text = item.materialTrend,
                                                fontSize = 8.5.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = TigerOrangeLight
                                            )
                                            Text(
                                                text = "👥 " + item.crowdSource,
                                                fontSize = 8.sp,
                                                color = TextAsh
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Real Site filter and Quick Help
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Done by Us info text OR Trust builder filter toggle
                if (selectedSourceMode == "done_by_us") {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .background(GoldPrimary.copy(alpha = 0.15f), RoundedCornerShape(12.dp))
                            .border(0.5.dp, GoldPrimary.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
                            .padding(horizontal = 10.dp, vertical = 6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Verified,
                            contentDescription = "Verified Icon",
                            tint = GoldAccent,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "100% Tiger Site Works",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = GoldAccent
                        )
                    }
                } else {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .background(SlateMedium, RoundedCornerShape(12.dp))
                            .clickable { realSitesOnly = !realSitesOnly }
                            .padding(horizontal = 10.dp, vertical = 6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Verified,
                            contentDescription = "Verified Icon",
                            tint = if (realSitesOnly) GoldPrimary else TextAsh,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Real Sites Only",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (realSitesOnly) GoldPrimary else TextAsh
                        )
                    }
                }

                Text(
                    text = "${filteredPhotos.size} Decors Loaded",
                    fontSize = 11.sp,
                    color = TextAsh,
                    fontWeight = FontWeight.Bold
                )
            }

            if (filteredPhotos.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            imageVector = Icons.Default.PhotoAlbum,
                            contentDescription = null,
                            tint = TextAsh,
                            modifier = Modifier.size(48.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            "No matching designs in this category.",
                            color = TextAsh,
                            fontSize = 13.sp
                        )
                    }
                }
            } else {
                // Photo Grid
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 12.dp),
                    contentPadding = PaddingValues(bottom = 90.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(filteredPhotos, key = { it.id }) { photo ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(230.dp)
                                .clickable { activeLightboxPhoto = photo }
                                .testTag("photo_card_${photo.id}"),
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = CharcoalDark),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Box(modifier = Modifier.fillMaxSize()) {
                                // High quality Unsplash Image loaded via Coil
                                AsyncImage(
                                    model = ImageRequest.Builder(context)
                                        .data(photo.imageUrl)
                                        .crossfade(true)
                                        .build(),
                                    contentDescription = photo.title,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(150.dp)
                                )

                                // Real Event / Site Badges
                                if (photo.isRealSite) {
                                    Row(
                                        modifier = Modifier
                                            .align(Alignment.TopStart)
                                            .padding(6.dp)
                                            .background(VelvetBlack.copy(alpha = 0.85f), RoundedCornerShape(6.dp))
                                            .border(0.5.dp, GoldPrimary, RoundedCornerShape(6.dp))
                                            .padding(horizontal = 6.dp, vertical = 2.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Verified,
                                            contentDescription = "Real",
                                            tint = GoldAccent,
                                            modifier = Modifier.size(10.dp)
                                        )
                                        Spacer(modifier = Modifier.width(3.dp))
                                        Text(
                                            text = "On-Site",
                                            fontSize = 8.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = TextIvory
                                        )
                                    }
                                }

                                // Popular Design badge
                                if (photo.isPopular) {
                                    Row(
                                        modifier = Modifier
                                            .align(Alignment.TopEnd)
                                            .padding(6.dp)
                                            .background(TigerOrange.copy(alpha = 0.9f), RoundedCornerShape(6.dp))
                                            .padding(horizontal = 6.dp, vertical = 2.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.ElectricBolt,
                                            contentDescription = "Popular",
                                            tint = TextIvory,
                                            modifier = Modifier.size(9.dp)
                                        )
                                        Spacer(modifier = Modifier.width(2.dp))
                                        Text(
                                            text = "POPULAR",
                                            fontSize = 8.sp,
                                            fontWeight = FontWeight.ExtraBold,
                                            color = TextIvory
                                        )
                                    }
                                }

                                // Text block
                                Column(
                                    modifier = Modifier
                                        .align(Alignment.BottomStart)
                                        .fillMaxWidth()
                                        .background(
                                            Brush.verticalGradient(
                                                listOf(Color.Transparent, CharcoalDark.copy(alpha = 0.4f), CharcoalDark)
                                            )
                                        )
                                        .padding(8.dp)
                                ) {
                                    Text(
                                        text = photo.title,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = TextIvory,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Spacer(modifier = Modifier.height(1.dp))
                                    Text(
                                        text = if (photo.isRealSite) "@ ${photo.siteName}" else photo.category,
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = if (photo.isRealSite) GoldPrimary else TextAsh,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Beautiful Full-Screen Lightbox View with gesture-driven pinch-to-zoom & previous/next gallery walking
        AnimatedVisibility(
            visible = activeLightboxPhoto != null,
            enter = fadeIn() + expandIn(expandFrom = Alignment.Center),
            exit = fadeOut() + shrinkOut(shrinkTowards = Alignment.Center)
        ) {
            val photo = activeLightboxPhoto
            if (photo != null) {
                var scale by remember { mutableStateOf(1f) }
                var offset by remember { mutableStateOf(Offset.Zero) }

                // Reset zoom states upon switching active photo
                LaunchedEffect(photo.id) {
                    scale = 1f
                    offset = Offset.Zero
                }

                val currentIndex = filteredPhotos.indexOf(photo)

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black.copy(alpha = 0.95f))
                        .testTag("lightbox_overlay"),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        // Top Toolbar: Photo Index & Close Button
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            if (currentIndex != -1) {
                                Text(
                                    text = "DESIGN ${currentIndex + 1} OF ${filteredPhotos.size}",
                                    color = GoldPrimary,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 1.sp
                                )
                            } else {
                                Box(modifier = Modifier)
                            }

                            IconButton(
                                onClick = { activeLightboxPhoto = null },
                                modifier = Modifier
                                    .size(44.dp)
                                    .background(CharcoalDark, CircleShape)
                                    .testTag("btn_close_lightbox")
                            ) {
                                Icon(Icons.Default.Close, "Close Preview", tint = TextIvory)
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // Large Image Frame with Navigation Arrows Overlay
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .weight(1f, fill = false),
                            contentAlignment = Alignment.Center
                        ) {
                            // The Image with Zoom & Drag Support
                            Card(
                                shape = RoundedCornerShape(16.dp),
                                border = BorderStroke(1.dp, GoldPrimary.copy(alpha = 0.5f)),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 24.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(16.dp))
                                        .background(CharcoalDark)
                                ) {
                                    AsyncImage(
                                        model = ImageRequest.Builder(context)
                                            .data(photo.imageUrl)
                                            .crossfade(true)
                                            .build(),
                                        contentDescription = photo.title,
                                        contentScale = ContentScale.Fit,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .heightIn(max = 380.dp)
                                            .pointerInput(photo.id) {
                                                detectTransformGestures { _, pan, zoom, _ ->
                                                    scale = (scale * zoom).coerceIn(1f, 4.0f)
                                                    if (scale > 1f) {
                                                        offset = offset + pan
                                                    } else {
                                                        offset = Offset.Zero
                                                    }
                                                }
                                            }
                                            .graphicsLayer(
                                                scaleX = scale,
                                                scaleY = scale,
                                                translationX = offset.x,
                                                translationY = offset.y
                                            )
                                    )
                                }
                            }

                            // Left Walking Button
                            if (currentIndex > 0) {
                                Box(
                                    modifier = Modifier
                                        .align(Alignment.CenterStart)
                                        .padding(start = 2.dp)
                                ) {
                                    IconButton(
                                        onClick = {
                                            activeLightboxPhoto = filteredPhotos[currentIndex - 1]
                                        },
                                        modifier = Modifier
                                            .size(40.dp)
                                            .background(CharcoalDark.copy(alpha = 0.85f), CircleShape)
                                            .border(0.5.dp, GoldPrimary, CircleShape)
                                            .testTag("lightbox_prev_btn")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.KeyboardArrowLeft,
                                            contentDescription = "Previous Design",
                                            tint = GoldPrimary
                                        )
                                    }
                                }
                            }

                            // Right Walking Button
                            if (currentIndex != -1 && currentIndex < filteredPhotos.size - 1) {
                                Box(
                                    modifier = Modifier
                                        .align(Alignment.CenterEnd)
                                        .padding(end = 2.dp)
                                ) {
                                    IconButton(
                                        onClick = {
                                            activeLightboxPhoto = filteredPhotos[currentIndex + 1]
                                        },
                                        modifier = Modifier
                                            .size(40.dp)
                                            .background(CharcoalDark.copy(alpha = 0.85f), CircleShape)
                                            .border(0.5.dp, GoldPrimary, CircleShape)
                                            .testTag("lightbox_next_btn")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.KeyboardArrowRight,
                                            contentDescription = "Next Design",
                                            tint = GoldPrimary
                                        )
                                    }
                                }
                            }
                        }

                        // Reset zoom banner if active
                        if (scale > 1f) {
                            TextButton(
                                onClick = {
                                    scale = 1f
                                    offset = Offset.Zero
                                },
                                modifier = Modifier.padding(vertical = 4.dp)
                            ) {
                                Icon(Icons.Default.ZoomIn, contentDescription = null, tint = GoldPrimary, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "Reset Zoom (Pinch photo to zoom in/out)",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = GoldPrimary
                                )
                            }
                        } else {
                            Text(
                                text = "💡 Pinch photo to zoom & study details to evaluate decoration craft",
                                fontSize = 10.sp,
                                color = TextAsh,
                                modifier = Modifier.padding(vertical = 6.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // Bottom Text Card Info with interactive WhatsApp inquiry
                        Card(
                            modifier = Modifier.fillMaxWidth(0.95f),
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = CharcoalDark.copy(alpha = 0.85f)),
                            border = BorderStroke(0.5.dp, SlateMedium)
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = photo.title,
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = GoldAccent,
                                        modifier = Modifier.weight(1f)
                                    )
                                    if (photo.isRealSite) {
                                        Text(
                                            text = "REAL WORK",
                                            fontSize = 8.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = AccentGreen,
                                            modifier = Modifier
                                                .background(AccentGreen.copy(alpha = 0.15f), RoundedCornerShape(4.dp))
                                                .padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(6.dp))

                                Text(
                                    text = photo.description,
                                    fontSize = 11.sp,
                                    color = TextIvory,
                                    lineHeight = 15.sp
                                )

                                Spacer(modifier = Modifier.height(10.dp))

                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            imageVector = Icons.Default.Verified,
                                            contentDescription = null,
                                            tint = GoldPrimary,
                                            modifier = Modifier.size(14.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = if (photo.isRealSite) "@ ${photo.siteName}" else "Category: ${photo.category}",
                                            fontSize = 9.sp,
                                            color = TextAsh
                                        )
                                    }

                                    // Enquire about this specific setup
                                    Button(
                                        onClick = {
                                            try {
                                                val messageText = "🐅 *INQUIRY:* Hello Tiger Event Management! I am interested in booking your decoration setup: _*${photo.title}*_ (${photo.category}). Link: ${photo.imageUrl}"
                                                val intent = Intent(Intent.ACTION_VIEW).apply {
                                                    val encodedMessage = java.net.URLEncoder.encode(messageText, "UTF-8")
                                                    data = Uri.parse("https://api.whatsapp.com/send?phone=919538947177&text=$encodedMessage")
                                                }
                                                context.startActivity(intent)
                                            } catch (e: Exception) {
                                                Toast.makeText(context, "WhatsApp is not installed. Copying setup title!", Toast.LENGTH_SHORT).show()
                                            }
                                        },
                                        colors = ButtonDefaults.buttonColors(containerColor = GoldPrimary),
                                        shape = RoundedCornerShape(8.dp),
                                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                                        modifier = Modifier.height(28.dp)
                                    ) {
                                        Text(
                                            "ENQUIRE ON WHATSAPP",
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.ExtraBold,
                                            color = VelvetBlack
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
