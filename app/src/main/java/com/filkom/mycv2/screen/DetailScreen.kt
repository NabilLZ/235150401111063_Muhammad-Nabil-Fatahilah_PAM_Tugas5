package com.filkom.mycv2

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun DetailScreen(
    nim: String,
    nama: String,
    onNavigateToRegister: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "Halaman Detail CV",
            style = MaterialTheme.typography.headlineLarge,

            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(24.dp))


        Text(
            "Selamat Datang!",
            style = MaterialTheme.typography.titleLarge,

            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.secondary // Menggunakan warna sekunder untuk variasi
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text("NIM: $nim", style = MaterialTheme.typography.bodyLarge)
        Text("Nama: $nama", style = MaterialTheme.typography.bodyLarge)

        Spacer(modifier = Modifier.height(32.dp))


        Button(
            onClick = onNavigateToRegister,
            modifier = Modifier.fillMaxWidth(),

            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            )
        ) {
            Text(
                "Daftar Akun Baru",

                fontWeight = FontWeight.SemiBold
            )
        }
    }
}