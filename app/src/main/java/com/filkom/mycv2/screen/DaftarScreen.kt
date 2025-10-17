// Pastikan package sesuai dengan proyek Anda
package com.filkom.mycv2.screen

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.filkom.mycv2.*

@Composable
fun RegistrationScreen(navController: NavController) {
    var nim by remember { mutableStateOf("") }
    var nama by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val context = LocalContext.current

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Informasi Pengguna
        Text("Muhammad Nabil Fatahilah", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Text("NIM: 235150401111063", fontSize = 16.sp)
        Spacer(modifier = Modifier.height(48.dp))

        Text("Halaman Registrasi", fontSize = 24.sp, modifier = Modifier.padding(bottom = 24.dp))
        OutlinedTextField(value = nim, onValueChange = { nim = it }, label = { Text("NIM") }, modifier = Modifier.fillMaxWidth())
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(value = nama, onValueChange = { nama = it }, label = { Text("Nama Lengkap") }, modifier = Modifier.fillMaxWidth())
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") }, modifier = Modifier.fillMaxWidth())
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(value = password, onValueChange = { password = it }, label = { Text("Password") }, modifier = Modifier.fillMaxWidth(), visualTransformation = PasswordVisualTransformation())
        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = {
                if (nim.isNotBlank() && nama.isNotBlank() && email.isNotBlank() && password.isNotBlank()) {
                    registeredNim = nim
                    registeredNama = nama
                    registeredEmail = email
                    registeredPassword = password

                    Toast.makeText(context, "Registrasi Berhasil!", Toast.LENGTH_SHORT).show()
                    navController.popBackStack()
                } else {
                    Toast.makeText(context, "Semua data harus diisi!", Toast.LENGTH_SHORT).show()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("DAFTAR SEKARANG")
        }

        Spacer(modifier = Modifier.height(8.dp)) // Memberi jarak antar tombol

        // ## TOMBOL KEMBALI DITAMBAHKAN DI SINI ##
        OutlinedButton( // Menggunakan OutlinedButton agar stylenya beda
            onClick = {
                // Perintah untuk kembali ke layar sebelumnya
                navController.popBackStack()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("KEMBALI")
        }
    }
}