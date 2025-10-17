// Pastikan package sesuai dengan proyek Anda
package com.filkom.mycv2.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun DetailScreen(navController: NavController, nim: String, nama: String, email: String) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Informasi Pengguna
        Text("Muhammad Nabil Fatahilah", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Text("NIM: 235150401111063", fontSize = 16.sp)
        Spacer(modifier = Modifier.height(48.dp))

        Text("Selamat Datang!", fontSize = 24.sp, modifier = Modifier.padding(bottom = 24.dp))
        Text("NIM: $nim", fontSize = 20.sp, modifier = Modifier.padding(bottom = 8.dp))
        Text("Nama: $nama", fontSize = 20.sp, modifier = Modifier.padding(bottom = 8.dp))
        Text("Email: $email", fontSize = 20.sp, modifier = Modifier.padding(bottom = 32.dp))

        Button(
            onClick = {
                navController.popBackStack("login_screen", inclusive = false)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("LOGOUT")
        }
    }
}