package com.example.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.TigerOrange

@Composable
fun TigerLogo(
    modifier: Modifier = Modifier,
    showSubtitle: Boolean = true
) {
    val infiniteTransition = rememberInfiniteTransition(label = "logo_glow")
    
    // Heartbeat-like soft scale breathing animation
    val scale by infiniteTransition.animateFloat(
        initialValue = 0.96f,
        targetValue = 1.04f,
        animationSpec = infiniteRepeatable(
            animation = tween(2200, easing = EaseInOutSine),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )

    // Soft rotating outer spark glow
    val rotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(18000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "spin"
    )

    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .size(130.dp)
                .clip(CircleShape)
                .background(
                    Brush.radialGradient(
                        colors = listOf(Color(0xFF181308), Color(0xFF030302)),
                        radius = 220f
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            // Rotating Outer Gold Radial Rays (gives a luxurious glow)
            Canvas(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(2.dp)
            ) {
                // Outer Elegant Crest Circle
                drawCircle(
                    color = GoldAccent.copy(alpha = 0.25f),
                    radius = size.width / 2f - 6.dp.toPx(),
                    style = Stroke(width = 1.dp.toPx())
                )

                // Secondary Inner Golden Frame
                drawCircle(
                    color = GoldPrimary.copy(alpha = 0.6f),
                    radius = size.width / 2f - 12.dp.toPx(),
                    style = Stroke(width = 1.5f.dp.toPx())
                )
            }

            // Display the newly generated majestic Golden Tiger logo image
            Image(
                painter = painterResource(id = com.example.R.drawable.img_app_logo_1781100305436),
                contentDescription = "Tiger Event Management Logo",
                modifier = Modifier
                    .size(118.dp)
                    .clip(CircleShape)
                    .graphicsLayer(
                        scaleX = scale,
                        scaleY = scale
                    ),
                contentScale = ContentScale.Crop
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Brand Names referencing Tiger Event Management
        Text(
            text = "TIGER EVENT MANAGEMENT",
            fontSize = 18.sp,
            fontWeight = FontWeight.ExtraBold,
            color = GoldPrimary,
            letterSpacing = 2.5.sp,
            fontFamily = FontFamily.Serif
        )

        if (showSubtitle) {
            Spacer(modifier = Modifier.height(3.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = null,
                    tint = GoldAccent,
                    modifier = Modifier.size(10.dp)
                )
                Spacer(modifier = Modifier.width(5.dp))
                Text(
                    text = "CREATING UNFORGETTABLE EXPERIENCES",
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.White.copy(alpha = 0.75f),
                    letterSpacing = 1.2.sp
                )
                Spacer(modifier = Modifier.width(5.dp))
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = null,
                    tint = GoldAccent,
                    modifier = Modifier.size(10.dp)
                )
            }
        }
    }
}
