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
fun DaftarScreen(
    onNavigateToDetail: (nim: String, nama: String) -> Unit
) {
    var nim by remember { mutableStateOf("") }
    var nama by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var alamat by remember { mutableStateOf("") }

    val isFormValid = nim.isNotBlank() && nama.isNotBlank() && email.isNotBlank() && alamat.isNotBlank()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Halaman Daftar CV",
            style = MaterialTheme.typography.headlineLarge,

            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(32.dp))

        val textFieldColors = TextFieldDefaults.colors(
            focusedIndicatorColor = MaterialTheme.colorScheme.primary,
            focusedLabelColor = MaterialTheme.colorScheme.primary,
        )


        OutlinedTextField(value = nim, onValueChange = { nim = it }, label = { Text("NIM") }, modifier = Modifier.fillMaxWidth(), colors = textFieldColors)
        Spacer(modifier = Modifier.height(8.dp))


        OutlinedTextField(value = nama, onValueChange = { nama = it }, label = { Text("Nama") }, modifier = Modifier.fillMaxWidth(), colors = textFieldColors)
        Spacer(modifier = Modifier.height(8.dp))


        OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") }, modifier = Modifier.fillMaxWidth(), colors = textFieldColors)
        Spacer(modifier = Modifier.height(8.dp))


        OutlinedTextField(value = alamat, onValueChange = { alamat = it }, label = { Text("Alamat") }, modifier = Modifier.fillMaxWidth(), colors = textFieldColors)
        Spacer(modifier = Modifier.height(24.dp))


        Button(
            onClick = {
                onNavigateToDetail(nim, nama)
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = isFormValid,

            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            )
        ) {
            Text(
                "SIMPAN",

                fontWeight = FontWeight.SemiBold
            )
        }
    }
}