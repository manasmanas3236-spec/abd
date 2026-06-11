package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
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
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.ui.theme.*
import com.example.ui.utils.EventData
import com.example.ui.utils.EventPhoto
import com.example.ui.utils.MakeupService
import com.example.ui.viewmodel.TigerEventsViewModel

@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
@Composable
fun MakeupScreen(
    viewModel: TigerEventsViewModel,
    onNavigateToTab: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var selectedFilter by remember { mutableStateOf("All") }
    var activeLightboxPhoto by remember { mutableStateOf<EventPhoto?>(null) }

    val filterOptions = listOf("All", "Bridal Makeup", "Hair Grooming", "Saree Draping", "Other Styles")

    // Helper to categorize services for interactive filtering
    val filteredServices = EventData.makeupServices.filter { service ->
        when (selectedFilter) {
            "All" -> true
            "Bridal Makeup" -> service.name.contains("Bridal", ignoreCase = true) || service.name.contains("Dewy", ignoreCase = true)
            "Hair Grooming" -> service.name.contains("Hair", ignoreCase = true) || service.name.contains("Grooming", ignoreCase = true) || service.name.contains("Groom", ignoreCase = true)
            "Saree Draping" -> service.name.contains("Saree", ignoreCase = true)
            "Other Styles" -> service.name.contains("Soft Glam", ignoreCase = true) || service.name.contains("Glass-Glow", ignoreCase = true)
            else -> true
        }
    }

    // Filtered makeup work photos
    val makeupPortfolio = EventData.photos.filter { it.category == "Bridal Makeup & Styling" }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Transparent)
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(top = 16.dp, bottom = 120.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header Banner Block
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("makeup_header_card"),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = CharcoalDark.copy(alpha = 0.85f)),
                    border = BorderStroke(1.dp, GoldPrimary.copy(alpha = 0.3f))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "👑 BESPOKE GROOMING & STYLING",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = GoldPrimary,
                            letterSpacing = 1.5.sp
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Advanced Makeup & Saree Draping",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextIvory,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Professional Bangalore bridal artists delivering flawless HD water-proof makeovers, pristine silk drapes, and traditional floral braided coiffure.",
                            fontSize = 12.sp,
                            color = TextAsh,
                            textAlign = TextAlign.Center,
                            lineHeight = 16.sp
                        )
                    }
                }
            }

            // Category Scrollable Filter
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Filter Styling Styles",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = GoldPrimary
                    )
                    LazyRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(filterOptions) { filter ->
                            val selected = selectedFilter == filter
                            FilterChip(
                                selected = selected,
                                onClick = { selectedFilter = filter },
                                label = { Text(text = filter, fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = GoldPrimary,
                                    selectedLabelColor = VelvetBlack,
                                    containerColor = CharcoalDark,
                                    labelColor = TextAsh
                                ),
                                border = FilterChipDefaults.filterChipBorder(
                                    enabled = true,
                                    selected = selected,
                                    selectedBorderColor = GoldPrimary,
                                    borderColor = SlateMedium
                                ),
                                modifier = Modifier.testTag("filter_chip_$filter")
                            )
                        }
                    }
                }
            }

            // Services showcase
            items(filteredServices) { service ->
                val savings = service.marketPrice - service.tigerPrice
                val savingsPercent = ((savings / service.marketPrice) * 100).toInt()

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("makeup_service_${service.name.replace(" ", "_")}"),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = CharcoalDark.copy(alpha = 0.9f)),
                    border = BorderStroke(0.5.dp, GoldSecondary.copy(alpha = 0.2f))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Top
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = service.name,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = TextIvory
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = service.description,
                                    fontSize = 11.sp,
                                    color = TextAsh,
                                    lineHeight = 15.sp
                                )
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            // Sparkly discount badge
                            Box(
                                modifier = Modifier
                                    .background(AccentGreen.copy(alpha = 0.15f), RoundedCornerShape(8.dp))
                                    .border(1.dp, AccentGreen.copy(alpha = 0.4f), RoundedCornerShape(8.dp))
                                    .padding(horizontal = 8.dp, vertical = 4.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "-$savingsPercent%",
                                    color = AccentGreen,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        // Price comparison box
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(VelvetBlack, RoundedCornerShape(10.dp))
                                .border(0.5.dp, SlateMedium, RoundedCornerShape(10.dp))
                                .padding(12.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(
                                        text = "BANGALORE MARKET RATE",
                                        fontSize = 8.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = TextAsh
                                    )
                                    Text(
                                        text = "Rs. ${service.marketPrice.toInt()}",
                                        fontSize = 14.sp,
                                        color = TextAsh,
                                        textDecoration = TextDecoration.LineThrough,
                                        fontWeight = FontWeight.Medium
                                    )
                                }

                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Icon(
                                        imageVector = Icons.Default.CompareArrows,
                                        contentDescription = null,
                                        tint = GoldPrimary,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Text(
                                        text = "SAVE RS. ${savings.toInt()}",
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = AccentGreen
                                    )
                                }

                                Column(horizontalAlignment = Alignment.End) {
                                    Text(
                                        text = "TIGER SPECIAL PRICE",
                                        fontSize = 8.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = GoldPrimary
                                    )
                                    Text(
                                        text = "Rs. ${service.tigerPrice.toInt()}",
                                        fontSize = 16.sp,
                                        color = GoldAccent,
                                        fontWeight = FontWeight.ExtraBold
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // Select as extra button
                        Button(
                            onClick = {
                                viewModel.calcMakeupOption.value = service.name
                                Toast.makeText(
                                    context,
                                    "Successfully added: ${service.name} as an Extra!",
                                    Toast.LENGTH_SHORT
                                ).show()
                                onNavigateToTab(1) // Redirect to booking calculator
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(44.dp)
                                .testTag("btn_add_extra_${service.name.replace(" ", "_")}"),
                            colors = ButtonDefaults.buttonColors(containerColor = GoldPrimary),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Icon(Icons.Default.Add, "Add as Extra Icon", tint = VelvetBlack, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "ADD AS EXTRA TO EVENT BOOKING",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = VelvetBlack
                            )
                        }
                    }
                }
            }

            // Professional Portfolio Section
            item {
                Column(modifier = Modifier.fillMaxWidth().padding(top = 12.dp)) {
                    Text(
                        text = "Previous Makeup & Styling Work",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = GoldPrimary
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Authentic photos captured from our actual bridal suites and wedding sites in Bangalore:",
                        fontSize = 11.sp,
                        color = TextAsh
                    )
                }
            }

            // Horizontal Photo portfolio list
            item {
                LazyRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 24.dp)
                ) {
                    items(makeupPortfolio) { photo ->
                        Card(
                            modifier = Modifier
                                .width(180.dp)
                                .height(220.dp)
                                .clickable { activeLightboxPhoto = photo }
                                .testTag("makeup_photo_${photo.id}"),
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(0.5.dp, SlateMedium),
                            colors = CardDefaults.cardColors(containerColor = CharcoalDark)
                        ) {
                            Box(modifier = Modifier.fillMaxSize()) {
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

                                // Real Site Indicator Badge
                                if (photo.isRealSite) {
                                    Row(
                                        modifier = Modifier
                                            .align(Alignment.TopStart)
                                            .padding(6.dp)
                                            .background(VelvetBlack.copy(alpha = 0.82f), RoundedCornerShape(4.dp))
                                            .padding(horizontal = 4.dp, vertical = 2.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Verified,
                                            contentDescription = "On-site badge",
                                            tint = GoldPrimary,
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

                                // Info block at the bottom
                                Column(
                                    modifier = Modifier
                                        .align(Alignment.BottomStart)
                                        .fillMaxWidth()
                                        .background(CharcoalDark)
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
                                    Text(
                                        text = if (photo.isRealSite) photo.siteName else "@ Palace Suite",
                                        fontSize = 9.sp,
                                        color = GoldPrimary,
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

        // Animated Lightbox Overlay with gesture zoom and direct WhatsApp/Phone actions for Lead Artist Rada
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

                val currentIndex = makeupPortfolio.indexOf(photo)

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black.copy(alpha = 0.95f))
                        .testTag("makeup_lightbox"),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        // Top row with indicators and Close
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            if (currentIndex != -1) {
                                Text(
                                    text = "STYLING LOOK ${currentIndex + 1} OF ${makeupPortfolio.size}",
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

                            // Left Arrow button
                            if (currentIndex > 0) {
                                Box(
                                    modifier = Modifier
                                        .align(Alignment.CenterStart)
                                        .padding(start = 2.dp)
                                ) {
                                    IconButton(
                                        onClick = {
                                            activeLightboxPhoto = makeupPortfolio[currentIndex - 1]
                                        },
                                        modifier = Modifier
                                            .size(40.dp)
                                            .background(CharcoalDark.copy(alpha = 0.85f), CircleShape)
                                            .border(0.5.dp, GoldPrimary, CircleShape)
                                            .testTag("makeup_lightbox_prev_btn")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.KeyboardArrowLeft,
                                            contentDescription = "Previous look",
                                            tint = GoldPrimary
                                        )
                                    }
                                }
                            }

                            // Right Arrow button
                            if (currentIndex != -1 && currentIndex < makeupPortfolio.size - 1) {
                                Box(
                                    modifier = Modifier
                                        .align(Alignment.CenterEnd)
                                        .padding(end = 2.dp)
                                ) {
                                    IconButton(
                                        onClick = {
                                            activeLightboxPhoto = makeupPortfolio[currentIndex + 1]
                                        },
                                        modifier = Modifier
                                            .size(40.dp)
                                            .background(CharcoalDark.copy(alpha = 0.85f), CircleShape)
                                            .border(0.5.dp, GoldPrimary, CircleShape)
                                            .testTag("makeup_lightbox_next_btn")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.KeyboardArrowRight,
                                            contentDescription = "Next look",
                                            tint = GoldPrimary
                                        )
                                    }
                                }
                            }
                        }

                        // Reset zoom instruction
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
                                    text = "Reset Zoom (Pinch image to adjust)",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = GoldPrimary
                                )
                            }
                        } else {
                            Text(
                                text = "💡 Pinch to zoom. Study makeup base, lash, and draping details closely",
                                fontSize = 10.sp,
                                color = TextAsh,
                                modifier = Modifier.padding(vertical = 6.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // Unified Metadata & Action Details Card (Including lead stylist Rada)
                        Card(
                            modifier = Modifier.fillMaxWidth(0.95f),
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = CharcoalDark.copy(alpha = 0.9f)),
                            border = BorderStroke(0.5.dp, SlateMedium)
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = photo.title,
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = GoldPrimary,
                                        modifier = Modifier.weight(1f)
                                    )
                                    Text(
                                        text = "by RADA",
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = GoldAccent,
                                        modifier = Modifier
                                            .background(GoldAccent.copy(alpha = 0.12f), RoundedCornerShape(4.dp))
                                            .padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = photo.description,
                                    fontSize = 11.sp,
                                    color = TextIvory,
                                    lineHeight = 15.sp
                                )

                                Spacer(modifier = Modifier.height(10.dp))

                                Divider(color = SlateMedium.copy(alpha = 0.4f), thickness = 0.5.dp)

                                Spacer(modifier = Modifier.height(8.dp))

                                // Contact Stylist Row
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column {
                                        Text(
                                            text = "LEAD ARTIST: RADA",
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = GoldPrimary
                                        )
                                        Text(
                                            text = "+91 7619494975",
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = TextIvory
                                        )
                                    }

                                    // Dial & WhatsApp controls
                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        // WhatsApp Rada
                                        IconButton(
                                            onClick = {
                                                try {
                                                    val queryMsg = "Hi Rada! I saw your makeup design '${photo.title}' in the Tiger App portfolio and would love to hire you for my event styling!"
                                                    val intent = Intent(Intent.ACTION_VIEW).apply {
                                                        val encodedMsg = java.net.URLEncoder.encode(queryMsg, "UTF-8")
                                                        data = Uri.parse("https://api.whatsapp.com/send?phone=917619494975&text=$encodedMsg")
                                                    }
                                                    context.startActivity(intent)
                                                } catch (e: Exception) {
                                                    Toast.makeText(context, "WhatsApp is not installed. Contact Rada at +91 7619494975", Toast.LENGTH_SHORT).show()
                                                }
                                            },
                                            modifier = Modifier
                                                .size(32.dp)
                                                .background(AccentGreen.copy(alpha = 0.15f), CircleShape)
                                                .border(0.5.dp, AccentGreen, CircleShape)
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Chat,
                                                contentDescription = "WhatsApp Rada",
                                                tint = AccentGreen,
                                                modifier = Modifier.size(14.dp)
                                            )
                                        }

                                        // Call Rada
                                        IconButton(
                                            onClick = {
                                                try {
                                                    val dialIntent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:7619494975"))
                                                    context.startActivity(dialIntent)
                                                } catch (e: Exception) {
                                                    Toast.makeText(context, "Cannot dial. rada's phone is +91 7619494975", Toast.LENGTH_SHORT).show()
                                                }
                                            },
                                            modifier = Modifier
                                                .size(32.dp)
                                                .background(GoldPrimary.copy(alpha = 0.15f), CircleShape)
                                                .border(0.5.dp, GoldPrimary, CircleShape)
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Phone,
                                                contentDescription = "Call Rada",
                                                tint = GoldPrimary,
                                                modifier = Modifier.size(14.dp)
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
}
