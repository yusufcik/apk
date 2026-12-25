package com.example.securedatademo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF10172A)
private val Muted = Color(0xFF64748B)
private val Blue = Color(0xFF536DFE)
private val Surface = Color(0xFFF5F7FC)

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            SecureDemoApp()
        }
    }
}

@Composable
fun SecureDemoApp() {

    var selected by remember {
        mutableStateOf("Umumiy")
    }

    var showInfo by remember {
        mutableStateOf(false)
    }

    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Blue,
            background = Surface,
            surface = Color.White,
            onBackground = Ink,
            onSurface = Ink
        )
    ) {

        Scaffold(
            containerColor = Surface,

            bottomBar = {

                NavigationBar(
                    containerColor = Color.White
                ) {

                    listOf(
                        "Umumiy",
                        "Ruxsatlar",
                        "Demo"
                    ).forEach { item ->

                        NavigationBarItem(
                            selected = selected == item,

                            onClick = {
                                selected = item
                            },

                            icon = {

                                Icon(
                                    when (item) {
                                        "Ruxsatlar" ->
                                            Icons.Default.Security

                                        "Demo" ->
                                            Icons.Default.Image

                                        else ->
                                            Icons.Default.Dashboard
                                    },

                                    contentDescription = null
                                )
                            },

                            label = {
                                Text(item)
                            }
                        )
                    }
                }
            }

        ) { padding ->

            Column(
                Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp),

                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                Header()

                when (selected) {

                    "Ruxsatlar" -> PermissionsScreen()

                    "Demo" -> DemoScreen()

                    else -> HomeScreen(
                        onInfo = {
                            showInfo = true
                        }
                    )
                }
            }
        }

        if (showInfo) {

            AlertDialog(
                onDismissRequest = {
                    showInfo = false
                },

                title = {
                    Text("Maxfiylik birinchi o‘rinda")
                },

                text = {
                    Text(
                        "Bu o‘quv demonstratsiyasi. " +
                        "Ilova kontaktlar, rasmlar yoki joylashuvga kirmaydi " +
                        "va hech qanday shaxsiy ma’lumotni internetga yubormaydi."
                    )
                },

                confirmButton = {

                    TextButton(
                        onClick = {
                            showInfo = false
                        }
                    ) {
                        Text("Tushunarli")
                    }
                }
            )
        }
    }
}

@Composable
fun Header() {

    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {

        Box(
            Modifier
                .size(44.dp)
                .background(
                    Brush.linearGradient(
                        listOf(
                            Blue,
                            Color(0xFF8B5CF6)
                        )
                    ),
                    RoundedCornerShape(14.dp)
                ),

            contentAlignment = Alignment.Center
        ) {

            Icon(
                Icons.Default.Shield,
                contentDescription = null,
                tint = Color.White
            )
        }

        Spacer(Modifier.width(12.dp))

        Column {

            Text(
                "SecureData",
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold,
                color = Ink
            )

            Text(
                "Privacy & permission demo",
                fontSize = 12.sp,
                color = Muted
            )
        }

        Spacer(Modifier.weight(1f))

        Surface(
            shape = RoundedCornerShape(50),
            color = Color(0xFFE8F7EF)
        ) {

            Text(
                "TEST MODE",

                Modifier.padding(
                    horizontal = 10.dp,
                    vertical = 6.dp
                ),

                color = Color(0xFF16834A),
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun HomeScreen(onInfo: () -> Unit) {

    Box(
        Modifier
            .fillMaxWidth()
            .background(
                Brush.linearGradient(
                    listOf(
                        Color(0xFF202B55),
                        Color(0xFF536DFE)
                    )
                ),
                RoundedCornerShape(24.dp)
            )
            .padding(22.dp)
    ) {

        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Text(
                "Ma’lumotlaringiz — o‘zingizning nazoratingizda",

                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                "Ruxsatlar qanday ishlashini xavfsiz demo rejimida o‘rganing.",

                color = Color(0xFFDCE3FF),
                fontSize = 14.sp
            )

            Button(
                onClick = onInfo,

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White,
                    contentColor = Blue
                )
            ) {

                Text("Maxfiylik haqida")
            }
        }
    }

    Text(
        "Ko‘rsatkichlar",
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold
    )

    Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        StatCard(
            "Demo yozuvlar",
            "3",
            Icons.Default.Dataset,
            Modifier.weight(1f)
        )

        StatCard(
            "Faol ruxsatlar",
            "0",
            Icons.Default.VerifiedUser,
            Modifier.weight(1f)
        )
    }

    Card(
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {

        Column(
            Modifier.padding(16.dp),

            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Icon(
                    Icons.Default.Info,
                    null,
                    tint = Blue
                )

                Spacer(Modifier.width(8.dp))

                Text(
                    "Muhim eslatma",
                    fontWeight = FontWeight.Bold
                )
            }

            Text(
                "Bu ilova haqiqiy kontaktlar, suratlar yoki joylashuvni o‘qimaydi. " +
                "Barcha ko‘rsatilgan ma’lumotlar namunaviy.",

                color = Muted,
                fontSize = 13.sp
            )
        }
    }
}

@Composable
fun StatCard(
    title: String,
    value: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    modifier: Modifier = Modifier
) {

    Card(
        modifier,

        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {

        Column(
            Modifier.padding(16.dp),

            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            Icon(
                icon,
                null,
                tint = Blue
            )

            Text(
                value,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                title,
                color = Muted,
                fontSize = 12.sp
            )
        }
    }
}

@Composable
fun PermissionsScreen() {

    Text(
        "Ruxsatlar haqida",
        fontSize = 22.sp,
        fontWeight = FontWeight.Bold
    )

    Text(
        "Quyidagi kartalar Android ruxsatlari nima uchun so‘ralishini tushuntiradi. " +
        "Ular bu demoda yoqilmaydi.",

        color = Muted,
        fontSize = 13.sp
    )

    PermissionCard(
        Icons.Default.PhotoLibrary,
        "Rasmlar",
        "Faqat foydalanuvchi tanlagan media fayllarga kirish uchun Photo Picker ishlatilishi mumkin."
    )

    PermissionCard(
        Icons.Default.LocationOn,
        "Joylashuv",
        "Joylashuv faqat aniq vazifa uchun, tushunarli izoh va foydalanuvchi roziligi bilan ishlatilishi kerak."
    )

    PermissionCard(
        Icons.Default.Contacts,
        "Kontaktlar",
        "Kontaktlar maxsus himoyalangan ma’lumotdir. Kerak bo‘lmasa, umuman so‘ramang."
    )

    PermissionCard(
        Icons.Default.Notifications,
        "Bildirishnomalar",
        "Bildirishnomalar uchun Android versiyasiga qarab alohida ruxsat talab qilinishi mumkin."
    )
}

@Composable
fun PermissionCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    description: String
) {

    Card(
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {

        Row(
            Modifier.padding(16.dp),
            verticalAlignment = Alignment.Top
        ) {

            Icon(
                icon,
                null,
                tint = Blue,
                modifier = Modifier.size(26.dp)
            )

            Spacer(Modifier.width(12.dp))

            Column(
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {

                Text(
                    title,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    description,
                    color = Muted,
                    fontSize = 13.sp
                )

                Text(
                    "Demo: so‘ralmagan",
                    color = Color(0xFF16834A),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

@Composable
fun DemoScreen() {

    Text(
        "Namunaviy ma’lumotlar",
        fontSize = 22.sp,
        fontWeight = FontWeight.Bold
    )

    Text(
        "Quyidagi yozuvlar to‘liq sun’iy. Haqiqiy qurilmadan olinmagan.",

        color = Muted,
        fontSize = 13.sp
    )

    DemoRecord(
        "Rasm namunasi",
        "sample_photo_01.jpg",
        Icons.Default.Image
    )

    DemoRecord(
        "Joylashuv namunasi",
        "Toshkent (shartli demo nuqta)",
        Icons.Default.LocationOn
    )

    DemoRecord(
        "Kontakt namunasi",
        "Ali Demo — +998 00 000 00 00",
        Icons.Default.Person
    )

    var consent by remember {
        mutableStateOf(false)
    }

    Card(
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {

        Column(
            Modifier.padding(16.dp),

            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            Text(
                "Demo tasdiqlash",
                fontWeight = FontWeight.Bold
            )

            Text(
                "Bu tugma faqat lokal namuna holatini o‘zgartiradi; " +
                "hech narsa internetga yuborilmaydi.",

                color = Muted,
                fontSize = 12.sp
            )

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Checkbox(
                    checked = consent,
                    onCheckedChange = {
                        consent = it
                    }
                )

                Text(
                    "Namunaviy ma’lumotlarni ko‘rsatishga roziman",
                    fontSize = 12.sp
                )
            }

            Button(
                onClick = {
                    consent = !consent
                },

                enabled = consent,

                modifier = Modifier.fillMaxWidth()
            ) {

                Text("Demo tasdiqlandi")
            }
        }
    }
}

@Composable
fun DemoRecord(
    title: String,
    value: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector
) {

    Card(
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {

        Row(
            Modifier
                .fillMaxWidth()
                .padding(16.dp),

            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(
                icon,
                null,
                tint = Blue
            )

            Spacer(Modifier.width(12.dp))

            Column {

                Text(
                    title,
                    fontWeight = FontWeight.SemiBold
                )

                Text(
                    value,
                    color = Muted,
                    fontSize = 12.sp
                )
            }
        }
    }
}
