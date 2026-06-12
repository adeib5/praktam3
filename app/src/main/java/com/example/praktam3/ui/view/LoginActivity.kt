package com.example.praktam3.ui.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.praktam3.ui.theme.*

@Composable
fun LoginActivity(onLoginSuccess: () -> Unit) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var showError by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier.fillMaxSize().background(GrayBackground),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Selamat Datang!", color = WhiteText, fontSize = 28.sp, fontWeight = FontWeight.Bold)
            Text("Masuk ke Gamers Hub", color = GrayText, fontSize = 16.sp)
            
            Spacer(modifier = Modifier.height(32.dp))
            TextField(
                value = email,
                onValueChange = { email = it; if (showError) showError = false },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Email", color = GrayText) },
                leadingIcon = { Icon(Icons.Default.Email, null, tint = PurpleAccent) },
                isError = showError && email.isBlank(),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = GrayCard,
                    unfocusedContainerColor = GrayCard,
                    focusedIndicatorColor = PurpleAccent,
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedTextColor = WhiteText,
                    unfocusedTextColor = WhiteText,
                    errorContainerColor = GrayCard
                ),
                shape = RoundedCornerShape(12.dp),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))
            TextField(
                value = password,
                onValueChange = { password = it; if (showError) showError = false },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Password", color = GrayText) },
                leadingIcon = { Icon(Icons.Default.Lock, null, tint = PurpleAccent) },
                isError = showError && password.isBlank(),
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = GrayCard,
                    unfocusedContainerColor = GrayCard,
                    focusedIndicatorColor = PurpleAccent,
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedTextColor = WhiteText,
                    unfocusedTextColor = WhiteText,
                    errorContainerColor = GrayCard
                ),
                shape = RoundedCornerShape(12.dp),
                singleLine = true
            )

            if (showError) {
                Text("Email dan password wajib diisi!", color = Color.Red, fontSize = 12.sp, modifier = Modifier.padding(top = 8.dp).align(Alignment.Start))
            }

            Spacer(modifier = Modifier.height(32.dp))
            Button(
                onClick = { if (email.isNotBlank() && password.isNotBlank()) onLoginSuccess() else showError = true },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = PurplePrimary, contentColor = OnPurple),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Masuk Sekarang", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
        }
    }
}
