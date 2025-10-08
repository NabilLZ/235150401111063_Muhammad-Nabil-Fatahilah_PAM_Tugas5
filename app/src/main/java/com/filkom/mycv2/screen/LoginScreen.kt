package com.filkom.mycv2

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun LoginScreen(
    onNavigateToDetail: (nim: String, nama: String) -> Unit,
    onNavigateToRegister: () -> Unit
) {
    var nimInput by remember { mutableStateOf("235150401111063") }
    var namaInput by remember { mutableStateOf("Muhammad Nabil Fatahilah") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "Halaman Login CV",
            style = MaterialTheme.typography.headlineLarge,

            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(32.dp))


        OutlinedTextField(
            value = nimInput,
            onValueChange = { nimInput = it },
            label = { Text("NIM") },
            modifier = Modifier.fillMaxWidth(),

            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = MaterialTheme.colorScheme.primary,
                focusedLabelColor = MaterialTheme.colorScheme.primary,
            )
        )
        Spacer(modifier = Modifier.height(16.dp))


        OutlinedTextField(
            value = namaInput,
            onValueChange = { namaInput = it },
            label = { Text("Nama") },
            modifier = Modifier.fillMaxWidth(),

            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = MaterialTheme.colorScheme.primary,
                focusedLabelColor = MaterialTheme.colorScheme.primary,
            )
        )
        Spacer(modifier = Modifier.height(24.dp))


        Button(
            onClick = {
                onNavigateToDetail(nimInput, namaInput)
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = nimInput.isNotBlank() && namaInput.isNotBlank(),

            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary // Warna teks di atas warna primer (biasanya putih)
            )
        ) {
            Text(
                "Login",

                fontWeight = FontWeight.SemiBold
            )
        }
        Spacer(modifier = Modifier.height(16.dp))


        OutlinedButton(
            onClick = onNavigateToRegister,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "Daftar",

                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}