package com.shikantoptical.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF101B35)
private val Gold = Color(0xFFD5AD55)
private val Cream = Color(0xFFF7F5F0)
private val White = Color.White

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            OpticalApp()
        }
    }
}

@Composable
fun OpticalApp() {
    var selectedTab by remember { mutableIntStateOf(0) }

    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Navy,
            secondary = Gold,
            background = Cream,
            surface = White
        )
    ) {
        Scaffold(
            containerColor = Cream,
            bottomBar = {
                NavigationBar(
                    containerColor = White
                ) {
                    NavigationBarItem(
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 },
                        icon = { Icon(Icons.Default.Home, null) },
                        label = { Text("Home") }
                    )

                    NavigationBarItem(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        icon = { Icon(Icons.Default.People, null) },
                        label = { Text("Customers") }
                    )

                    NavigationBarItem(
                        selected = selectedTab == 2,
                        onClick = { selectedTab = 2 },
                        icon = { Icon(Icons.Default.Receipt, null) },
                        label = { Text("Billing") }
                    )

                    NavigationBarItem(
                        selected = selectedTab == 3,
                        onClick = { selectedTab = 3 },
                        icon = { Icon(Icons.Default.Inventory, null) },
                        label = { Text("Stock") }
                    )

                    NavigationBarItem(
                        selected = selectedTab == 4,
                        onClick = { selectedTab = 4 },
                        icon = { Icon(Icons.Default.Assessment, null) },
                        label = { Text("Reports") }
                    )
                }
            }
        ) { padding ->

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
            ) {
                when (selectedTab) {
                    0 -> HomeDashboard(
                        onCustomersClick = { selectedTab = 1 }
                    )

                    1 -> CustomerScreen()

                    2 -> FeaturePage("Billing", "Manage customer bills")

                    3 -> FeaturePage("Inventory", "Manage frames and lenses")

                    4 -> FeaturePage("Reports", "View shop reports")
                }
            }
        }
    }
}

@Composable
fun HomeDashboard(onCustomersClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Cream)
            .verticalScroll(rememberScrollState())
            .padding(18.dp)
    ) {
        Card(
            colors = CardDefaults.cardColors(
                containerColor = Navy
            ),
            shape = RoundedCornerShape(22.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(22.dp)
            ) {
                Text(
                    "SHIKANT OPTICAL",
                    color = Gold,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(8.dp))

                Text(
                    "SMART EYE CARE & SHOP MANAGEMENT",
                    color = White,
                    fontSize = 11.sp
                )

                Spacer(Modifier.height(22.dp))

                Text(
                    "Welcome Back!",
                    color = White,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    "Your shop, your business, your control.",
                    color = Gold,
                    fontSize = 13.sp
                )
            }
        }

        Spacer(Modifier.height(22.dp))

        Text(
            "Shop Overview",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Navy
        )

        Spacer(Modifier.height(12.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            OverviewCard(
                "Customers",
                "Open customer list",
                Modifier.weight(1f),
                onCustomersClick
            )

            OverviewCard(
                "Eye Testing",
                "Coming soon",
                Modifier.weight(1f),
                {}
            )
        }

        Spacer(Modifier.height(12.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            OverviewCard(
                "Billing",
                "Coming soon",
                Modifier.weight(1f),
                {}
            )

            OverviewCard(
                "Inventory",
                "Coming soon",
                Modifier.weight(1f),
                {}
            )
        }

        Spacer(Modifier.height(22.dp))

        Text(
            "Shop Management",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Navy
        )

        Spacer(Modifier.height(12.dp))

        Button(
            onClick = onCustomersClick,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Navy
            ),
            shape = RoundedCornerShape(14.dp)
        ) {
            Icon(Icons.Default.People, null)
            Spacer(Modifier.width(8.dp))
            Text("Manage Customers")
        }

        Spacer(Modifier.height(20.dp))

        Text(
            "SHIKANT OPTICAL • AMGAON",
            color = Gold,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun OverviewCard(
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .height(115.dp)
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = White
        ),
        shape = RoundedCornerShape(18.dp),
        elevation = CardDefaults.cardElevation(3.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(15.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                title,
                color = Navy,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(6.dp))

            Text(
                subtitle,
                color = Gold,
                fontSize = 11.sp
            )
        }
    }
}

@Composable
fun FeaturePage(title: String, subtitle: String) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Cream)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            title,
            color = Navy,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(10.dp))

        Text(
            subtitle,
            color = Gold,
            fontSize = 15.sp
        )
    }
}
