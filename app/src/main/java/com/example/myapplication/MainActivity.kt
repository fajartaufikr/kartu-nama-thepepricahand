package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.filled.Person as Person
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource

//MESIN UTAMA APLIKASI
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Memanggil desain di sini agar muncul di HP
            TampilanKartuNama()
        }
    }
}

//KODE DESAIN KARTU NAMA KITA
@Composable
fun TampilanKartuNama() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFDF5E6)), // Warna krem
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceAround
    ) {
        // --- BAGIAN ATAS: LOGO DAN NAMA BRAND ---
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Image(
                painter = painterResource(id = R.drawable.thepepricahand), //
                contentDescription = "Logo The Peprica",
                modifier = Modifier
                    .size(150.dp) // Sesuaikan ukuran sesuai kebutuhan
                    .padding(bottom = 16.dp)
            )
            Text(
                text = "THE PEPPRICA HAND BOUQUET",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF333333)
            )
            Text(
                text = "Founded By Fajartaufik",
                fontSize = 16.sp,
                color = Color(0xFF333333),
                fontWeight = FontWeight.Medium
            )
        }

        // --- INFO KONTAK ---
        Column(
            modifier = Modifier.padding(bottom = 32.dp),
            horizontalAlignment = Alignment.Start
        ) {
            // Baris Telepon
            InfoKontak(
                icon = Icons.Default.Phone,
                teks = "+62 896 3643 4200",
                warna = Color(0xFF8B0000)
            )
            // Baris Media Sosial
            InfoKontak(
                icon = Icons.Default.Share,
                teks = "@thepeprica.bouquet",
                warna = Color(0xFF8B0000)
            )
            // Baris Alamat / Email
            InfoKontak(
                icon = Icons.Default.Email,
                teks = "thepepricahand.bouquet@gmail.com",
                warna = Color(0xFF8B0000)
            )
        }
    }
}

// Fungsi tambahan agar kode di atas tidak berulang-ulang (Prinsip DRY)
@Preview(showBackground = true)
@Composable
fun PreviewKartuNama() {
    // Fungsi ini menyuruh Android Studio menampilkan hasil desain
    TampilanKartuNama()
}
@Composable
fun InfoKontak(icon: androidx.compose.ui.graphics.vector.ImageVector, teks: String, warna: Color) {
    Row(
        modifier = Modifier.padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(imageVector = icon, contentDescription = null, tint = warna)
        Spacer(modifier = Modifier.width(16.dp))
        Text(text = teks, color = Color(0xFF333333))
    }
}