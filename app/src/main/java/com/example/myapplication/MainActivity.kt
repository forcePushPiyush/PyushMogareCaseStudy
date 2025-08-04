package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Info
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import coil.compose.AsyncImage
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApplicationTheme {
                val navController = rememberNavController()

                Scaffold(
                    bottomBar = { BottomNavBar(navController) }
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = "home",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable("home") { HomeScreen(sampleRestaurants) }
                        composable("order") { OrderScreen() }
                        composable("empty") { AboutScreen() }
                    }
                }
            }
        }
    }
}

data class Restaurant(
    val id: Int,
    val name: String,
    val cuisine: String,
    val rating: Double,
    val imageUrl: String
)

val sampleRestaurants = listOf(
    Restaurant(1, "Bombay Bistro", "Indian", 4.5, "https://source.unsplash.com/400x200/?indian-food"),
    Restaurant(2, "Pasta Palace", "Italian", 4.2, "https://source.unsplash.com/400x200/?pasta"),
    Restaurant(3, "Sushi Central", "Japanese", 4.7, "https://source.unsplash.com/400x200/?sushi"),
    Restaurant(4, "Taco Town", "Mexican", 4.0, "https://source.unsplash.com/400x200/?taco"),
    Restaurant(5, "Burger Barn", "American", 4.3, "https://source.unsplash.com/400x200/?burger")
)

@Composable
fun HomeScreen(restaurants: List<Restaurant>) {
    LazyColumn(modifier = Modifier.padding(16.dp)) {
        items(restaurants) { restaurant ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Column {
                    AsyncImage(
                        model = restaurant.imageUrl,
                        contentDescription = restaurant.name,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp)
                    )
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = restaurant.name, style = MaterialTheme.typography.titleLarge)
                        Text(text = "Cuisine: ${restaurant.cuisine}")
                        Text(text = "Rating: ${restaurant.rating}")
                    }
                }
            }
        }
    }
}

@Composable
fun OrderScreen() {
    val orders = listOf(
        "Order #1001: Butter Chicken + Naan",
        "Order #1002: Margherita Pizza",
        "Order #1003: California Sushi Roll"
    )
    LazyColumn(modifier = Modifier.padding(16.dp)) {
        items(orders) { order ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Text(order, modifier = Modifier.padding(16.dp))
            }
        }
    }
}

@Composable
fun AboutScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("About This App", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(8.dp))
        Text("Built for LogiNext case study.")
        Text("Powered by Jetpack Compose & Kotlin.")
    }
}

@Composable
fun BottomNavBar(navController: NavHostController) {
    NavigationBar {
        NavigationBarItem(
            icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
            label = { Text("Home") },
            selected = false,
            onClick = { navController.navigate("home") }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.ShoppingCart, contentDescription = "Order") },
            label = { Text("Order") },
            selected = false,
            onClick = { navController.navigate("order") }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Info, contentDescription = "About") },
            label = { Text("About") },
            selected = false,
            onClick = { navController.navigate("empty") }
        )
    }
}
