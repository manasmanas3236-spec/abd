package com.example.ui.screens

import android.widget.Toast
import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.*
import com.example.ui.viewmodel.TigerEventsViewModel

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LoginScreen(
    viewModel: TigerEventsViewModel,
    onLoginSuccess: () -> Unit,
    modifier: Modifier = Modifier
) {
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("Bangalore") }
    var agreementAccepted by remember { mutableStateOf(true) }

    val context = LocalContext.current

    Box(
        modifier = modifier
            .fillMaxSize()
            .luxuryBackground()
            .windowInsetsPadding(WindowInsets.safeDrawing),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // High-fidelity round emblem of the golden tiger
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(105.dp)
                    .shadow(16.dp, CircleShape, clip = false, ambientColor = GoldAccent, spotColor = GoldPrimary)
                    .border(
                        BorderStroke(
                            2.dp,
                            Brush.sweepGradient(colors = listOf(GoldPrimary, Color.Transparent, GoldAccent, Color.Transparent))
                        ),
                        shape = CircleShape
                    )
                    .padding(4.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_app_logo_1781100305436),
                    contentDescription = "Tiger Event Logo",
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Custom Display Typography
            Text(
                text = "SECURE BRAND LOGIN",
                fontSize = 18.sp,
                fontWeight = FontWeight.ExtraBold,
                color = GoldPrimary,
                letterSpacing = 2.5.sp,
                modifier = Modifier.testTag("login_screen_title")
            )

            Text(
                text = "Enter details to view tiger special offers & schedule setup trials.",
                fontSize = 10.5.sp,
                fontWeight = FontWeight.Normal,
                color = TextAsh,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Registry Input Form Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("login_form_card"),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = CharcoalDark.copy(alpha = 0.88f)),
                border = BorderStroke(1.dp, GoldPrimary.copy(alpha = 0.2f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Text(
                        text = "REGISTER NEW GUEST MEMBER",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = GoldAccent,
                        letterSpacing = 1.sp
                    )

                    // 1. Full name field
                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = { Text("Full Name") },
                        leadingIcon = { Icon(Icons.Default.Person, null, tint = GoldPrimary) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = GoldPrimary,
                            unfocusedBorderColor = SlateMedium,
                            focusedTextColor = TextIvory,
                            unfocusedTextColor = TextAsh,
                            focusedLabelColor = GoldPrimary,
                            unfocusedLabelColor = TextAsh
                        ),
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("login_name_input")
                    )

                    // 2. Phone field
                    OutlinedTextField(
                        value = phone,
                        onValueChange = { phone = it },
                        label = { Text("Phone / WhatsApp") },
                        leadingIcon = { Icon(Icons.Default.Phone, null, tint = GoldPrimary) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = GoldPrimary,
                            unfocusedBorderColor = SlateMedium,
                            focusedTextColor = TextIvory,
                            unfocusedTextColor = TextAsh,
                            focusedLabelColor = GoldPrimary,
                            unfocusedLabelColor = TextAsh
                        ),
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("login_phone_input")
                    )

                    // 3. Email field
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = { Text("Email (Optional)") },
                        leadingIcon = { Icon(Icons.Default.Email, null, tint = GoldPrimary) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = GoldPrimary,
                            unfocusedBorderColor = SlateMedium,
                            focusedTextColor = TextIvory,
                            unfocusedTextColor = TextAsh,
                            focusedLabelColor = GoldPrimary,
                            unfocusedLabelColor = TextAsh
                        ),
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("login_email_input")
                    )

                    // 4. Location / Venue City
                    OutlinedTextField(
                        value = location,
                        onValueChange = { location = it },
                        label = { Text("Event Venue Location") },
                        leadingIcon = { Icon(Icons.Default.Place, null, tint = GoldPrimary) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = GoldPrimary,
                            unfocusedBorderColor = SlateMedium,
                            focusedTextColor = TextIvory,
                            unfocusedTextColor = TextAsh,
                            focusedLabelColor = GoldPrimary,
                            unfocusedLabelColor = TextAsh
                        ),
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("login_location_input")
                    )

                    // Consent Toggles
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { agreementAccepted = !agreementAccepted }
                            .padding(vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = agreementAccepted,
                            onCheckedChange = { agreementAccepted = it },
                            colors = CheckboxDefaults.colors(
                                checkedColor = GoldPrimary,
                                uncheckedColor = SlateMedium,
                                checkmarkColor = VelvetBlack
                            ),
                            modifier = Modifier.testTag("login_agreement_checkbox")
                        )
                        HorizontalDivider(modifier = Modifier.width(4.dp), color = Color.Transparent)
                        Text(
                            text = "Agree to share details with Tiger Event Management for custom 24/7 quote planning.",
                            fontSize = 9.5.sp,
                            color = TextAsh,
                            lineHeight = 13.sp
                        )
                    }

                    // Submission Button
                    Button(
                        onClick = {
                            val trimmedName = name.trim()
                            val trimmedPhone = phone.trim()
                            if (trimmedName.isEmpty() || trimmedPhone.isEmpty()) {
                                Toast.makeText(context, "Please enter your Name and Phone Number to verify membership.", Toast.LENGTH_LONG).show()
                            } else {
                                viewModel.registerAndLoginUser(
                                    name = trimmedName,
                                    email = email.trim(),
                                    phone = trimmedPhone,
                                    location = location.trim(),
                                    onFinished = {
                                        Toast.makeText(context, "Successfully Logged in as: $trimmedName", Toast.LENGTH_SHORT).show()
                                        onLoginSuccess()
                                    }
                                )
                            }
                        },
                        enabled = agreementAccepted,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = GoldPrimary,
                            contentColor = VelvetBlack,
                            disabledContainerColor = SlateMedium,
                            disabledContentColor = TextAsh
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("login_submit_button")
                    ) {
                        Text(
                            text = "AUTHORIZE & ENTER APP",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Secure server info
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.Lock, contentDescription = null, tint = GoldPrimary.copy(alpha = 0.5f), modifier = Modifier.size(12.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "OFFLINE ENCRYPTED SYSTEM DATABASE",
                    fontSize = 8.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextAsh.copy(alpha = 0.5f),
                    letterSpacing = 1.sp
                )
            }
        }
    }
}
