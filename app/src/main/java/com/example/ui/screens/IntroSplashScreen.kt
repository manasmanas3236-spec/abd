package com.example.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun IntroSplashScreen(
    onFinish: () -> Unit,
    modifier: Modifier = Modifier
) {
    var startAnimation by remember { mutableStateOf(false) }
    var loadingProgress by remember { mutableStateOf(0f) }
    var currentStatusText by remember { mutableStateOf("Initializing royal decors...") }

    // Smooth entry scaling & opacity animations
    val scale by animateFloatAsState(
        targetValue = if (startAnimation) 1f else 0.65f,
        animationSpec = tween(durationMillis = 1400, easing = FastOutSlowInEasing),
        label = "logo_scale"
    )
    val opacity by animateFloatAsState(
        targetValue = if (startAnimation) 1f else 0f,
        animationSpec = tween(durationMillis = 1200, easing = LinearEasing),
        label = "logo_opacity"
    )
    val textOffsetY by animateDpAsState(
        targetValue = if (startAnimation) 0.dp else 45.dp,
        animationSpec = tween(durationMillis = 1400, easing = FastOutSlowInEasing),
        label = "text_offset"
    )

    // Pulse/Glow animation for the golden outer ring
    val infiniteTransition = rememberInfiniteTransition(label = "pulse_transition")
    val pulseGlow by infiniteTransition.animateFloat(
        initialValue = 0.85f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = EaseInOutSine),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse_glow"
    )

    // Coroutine triggers loading sequence & transition
    LaunchedEffect(Unit) {
        startAnimation = true
        
        // Dynamic loading steps & changing luxury captions
        val messages = listOf(
            0.0f to "Arranging pristine stages...",
            0.25f to "Igniting royal chandeliers...",
            0.5f to "Syncing premium floral portfolios...",
            0.75f to "Polishing Tiger special price lists...",
            0.9f to "Loading bespoke experiences..."
        )
        
        val totalSteps = 100
        val totalDurationMs = 2600
        val stepDelay = totalDurationMs / totalSteps
        
        for (step in 0..totalSteps) {
            delay(stepDelay.toLong())
            loadingProgress = step / 100f
            
            // Match progress with text message updates
            val matchedMsg = messages.lastOrNull { loadingProgress >= it.first }?.second
            if (matchedMsg != null) {
                currentStatusText = matchedMsg
            }
        }
        
        // Brief final delay before completing starting sequence
        delay(300)
        onFinish()
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .luxuryBackground(), // Renders the stunning royal starry canvas background
        contentAlignment = Alignment.Center
    ) {
        // Main Container styled centrally
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .graphicsLayer(
                    scaleX = scale,
                    scaleY = scale,
                    alpha = opacity
                )
        ) {
            // Elegant glowing card structure holding the brand mascot
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(175.dp)
                    .shadow(
                        elevation = (24.dp * pulseGlow),
                        shape = CircleShape,
                        clip = false,
                        ambientColor = GoldAccent,
                        spotColor = GoldPrimary
                    )
                    .border(
                        BorderStroke(
                            2.5.dp,
                            Brush.sweepGradient(
                                colors = listOf(
                                    GoldPrimary,
                                    Color.Transparent,
                                    GoldAccent,
                                    Color.Transparent,
                                    GoldPrimary
                                )
                            )
                        ),
                        shape = CircleShape
                    )
                    .padding(8.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_app_logo_1781100305436),
                    contentDescription = "Tiger Event Management Royal Mascot",
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Brand Header Typography
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.offset(y = textOffsetY)
            ) {
                Text(
                    text = "TIGER EVENT MANAGEMENT",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = GoldPrimary,
                    letterSpacing = 3.sp,
                    textAlign = TextAlign.Center,
                    fontFamily = FontFamily.SansSerif,
                    modifier = Modifier.testTag("splash_brand_title")
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Bespoke Weddings & Luxury Corporate Decors",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium,
                    color = TextAsh,
                    letterSpacing = 1.5.sp,
                    textAlign = TextAlign.Center,
                )

                Spacer(modifier = Modifier.height(3.dp))

                Text(
                    text = "Where Opulence Meets Perfection",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Light,
                    color = GoldAccent.copy(alpha = 0.75f),
                    letterSpacing = 1.sp,
                    textAlign = TextAlign.Center
                )
            }

            Spacer(modifier = Modifier.height(64.dp))

            // Premium Linear Loading Block
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .width(180.dp)
                    .offset(y = textOffsetY)
            ) {
                // Progress Bar with custom dual-gradient tint
                LinearProgressIndicator(
                    progress = { loadingProgress },
                    color = GoldPrimary,
                    trackColor = SlateMedium,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(3.5.dp)
                        .clip(RoundedCornerShape(3.dp))
                        .testTag("splash_loading_bar")
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = currentStatusText,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Medium,
                    color = TextAsh.copy(alpha = 0.85f),
                    textAlign = TextAlign.Center
                )
            }
        }

        // Bottom Brand Signature Footer
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(bottom = 24.dp)
                .graphicsLayer(alpha = opacity)
        ) {
            Text(
                text = "TIGER EVENTS PLATINUM SYSTEM • SECURED 24/7",
                fontSize = 8.5.sp,
                fontWeight = FontWeight.Bold,
                color = TextAsh.copy(alpha = 0.4f),
                letterSpacing = 2.sp
            )
        }
    }
}
