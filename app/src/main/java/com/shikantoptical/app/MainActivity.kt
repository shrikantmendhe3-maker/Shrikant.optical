
package com.shikantoptical.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF101B2D)
private val NavyLight = Color(0xFF1B2A40)
private val Gold = Color(0xFFD8B46A)
private val Cream = Color(0xFFF7F5EF)
private val White = Color.White
private val Muted = Color(0xFF8793A5)
private val Green = Color(0xFF299B78)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PremiumOpticalApp()
        }
    }
}

data class MenuItemData(
    val title: String,
    val subtitle: String,
    val icon: ImageVector
)

@Composable
fun PremiumOpticalApp() {
    var selectedTab by remember { mutableIntStateOf(0) }

    val tabs = listOf(
        "Home", "Customers", "Billing", "Inventory", "Reports"
    )

    val menuItems = listOf(
        MenuItemData("Customers", "Manage clients", Icons.Default.People),
        MenuItemData("Eye Testing", "Vision records", Icons.Default.Visibility),
        MenuItemData("Prescriptions", "Eye prescriptions", Icons.Default.Description),
        MenuItemData("New Billing", "Create invoice", Icons.Default.ReceiptLong),
        MenuItemData("Inventory", "Frames & lenses", Icons.Default.Inventory2),
        MenuItemData("Reports", "Business analytics", Icons.Default.BarChart),
        MenuItemData("Reminders", "Customer follow-up", Icons.Default.Notifications),
        MenuItemData("Settings", "Shop preferences", Icons.Default.Settings)
    )

    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Gold,
            background = Cream,
            surface = White
        )
    ) {
        Scaffold(
            containerColor = Cream,
            bottomBar = {
                NavigationBar(
                    containerColor = Navy,
                    contentColor = White
                ) {
                    val icons = listOf(
                        Icons.Default.Home,
                        Icons.Default.People,
                        Icons.Default.ReceiptLong,
                        Icons.Default.Inventory2,
                        Icons.Default.BarChart
                    )

                    tabs.forEachIndexed { index, label ->
                        NavigationBarItem(
                            selected = selectedTab == index,
                            onClick = { selectedTab = index },
                            icon = {
                                Icon(icons[index], contentDescription = label)
                            },
                            label = {
                                Text(label, fontSize = 10.sp)
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Gold,
                                selectedTextColor = Gold,
                                indicatorColor = NavyLight,
                                unselectedIconColor = Muted,
                                unselectedTextColor = Muted
                            )
                        )
                    }
                }
            }
        ) { padding ->

            when (selectedTab) {
                0 -> HomeDashboard(
                    menuItems,
                    Modifier.padding(padding)
                )

                1 -> CustomerScreen()

                2 -> SimplePage(
                    "Billing",
                    "Create and manage bills",
                    Icons.Default.ReceiptLong,
                    Modifier.padding(padding)
                )

                3 -> SimplePage(
                    "Inventory",
                    "Frames, lenses and stock",
                    Icons.Default.Inventory2,
                    Modifier.padding(padding)
                )

                else -> SimplePage(
                    "Reports",
                    "Shop performance overview",
                    Icons.Default.BarChart,
                    Modifier.padding(padding)
                )
            }
        }
    }
}

@Composable
fun HomeDashboard(
    menuItems: List<MenuItemData>,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Cream)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Navy,
                    RoundedCornerShape(
                        bottomStart = 30.dp,
                        bottomEnd = 30.dp
                    )
                )
                .padding(22.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(Gold, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.Visibility,
                        contentDescription = null,
                        tint = Navy,
                        modifier = Modifier.size(28.dp)
                    )
                }

                Spacer(Modifier.width(12.dp))

                Column(Modifier.weight(1f)) {
                    Text(
                        "SHIKANT OPTICAL",
                        color = Gold,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        "SMART EYE CARE & SHOP",
                        color = White.copy(alpha = 0.7f),
                        fontSize = 9.sp,
                        letterSpacing = 2.sp
                    )
                }

                IconButton(onClick = {}) {
                    Icon(
                        Icons.Default.Notifications,
                        contentDescription = "Notifications",
                        tint = Gold
                    )
                }
            }

            Spacer(Modifier.height(28.dp))

            Text(
                "WELCOME BACK 👋",
                color = Muted,
                fontSize = 11.sp,
                letterSpacing = 2.sp
            )

            Text(
                "Your Shop Dashboard",
                color = White,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(20.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                DashboardStat(
                    "Today's Sales",
                    "₹ 0",
                    Icons.Default.CurrencyRupee,
                    Modifier.weight(1f)
                )
                DashboardStat(
                    "Customers",
                    "0",
                    Icons.Default.People,
                    Modifier.weight(1f)
                )
            }

            Spacer(Modifier.height(12.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                DashboardStat(
                    "Pending Bills",
                    "0",
                    Icons.Default.Receipt,
                    Modifier.weight(1f)
                )
                DashboardStat(
                    "Stock Items",
                    "0",
                    Icons.Default.Inventory2,
                    Modifier.weight(1f)
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 18.dp, vertical = 16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(Modifier.weight(1f)) {
                    Text(
                        "Shop Management",
                        color = Navy,
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "Everything at one place",
                        color = Muted,
                        fontSize = 12.sp
                    )
                }

                Text(
                    "PREMIUM",
                    color = Gold,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.height(14.dp))

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(menuItems) { item ->
                    MenuCard(item)
                }
            }
        }
    }
}

@Composable
fun DashboardStat(
    title: String,
    value: String,
    icon: ImageVector,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = NavyLight
        )
    ) {
        Column(Modifier.padding(14.dp)) {
            Icon(
                icon,
                contentDescription = null,
                tint = Gold,
                modifier = Modifier.size(21.dp)
            )

            Spacer(Modifier.height(9.dp))

            Text(
                value,
                color = White,
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                title,
                color = Muted,
                fontSize = 11.sp
            )
        }
    }
}

@Composable
fun MenuCard(item: MenuItemData) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(112.dp)
            .clickable { },
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = White
        ),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(13.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(43.dp)
                    .background(
                        Gold.copy(alpha = 0.16f),
                        RoundedCornerShape(13.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    item.icon,
                    contentDescription = item.title,
                    tint = Navy,
                    modifier = Modifier.size(23.dp)
                )
            }

            Spacer(Modifier.width(10.dp))

            Column {
                Text(
                    item.title,
                    color = Navy,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp
                )

                Spacer(Modifier.height(4.dp))

                Text(
                    item.subtitle,
                    color = Muted,
                    fontSize = 10.sp
                )
            }
        }
    }
}

@Composable
fun SimplePage(
    title: String,
    subtitle: String,
    icon: ImageVector,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Cream)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .size(90.dp)
                .background(Gold.copy(alpha = 0.18f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                icon,
                contentDescription = null,
                tint = Navy,
                modifier = Modifier.size(45.dp)
            )
        }

        Spacer(Modifier.height(20.dp))

        Text(
            title,
            color = Navy,
            fontSize = 27.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(8.dp))

        Text(
            subtitle,
            color = Muted,
            fontSize = 14.sp
        )

        Spacer(Modifier.height(22.dp))

        Text(
            "More features coming soon",
            color = Gold,
            fontWeight = FontWeight.SemiBold
        )
    }
}
