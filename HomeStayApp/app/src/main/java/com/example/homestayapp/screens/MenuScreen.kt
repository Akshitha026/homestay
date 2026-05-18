package com.example.homestayapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

data class FoodItem(
    val name: String,
    val desc: String,
    val price: String,
    val rating: String,
    val image: String
)

@Composable
fun MenuScreen() {

    var showDialog by remember {
        mutableStateOf(false)
    }

    val foods = listOf(

        FoodItem(
            "Ragi Mudde",
            "Traditional Karnataka special",
            "₹120",
            "4.8",
            "https://www.indianhealthyrecipes.com/wp-content/uploads/2021/02/ragi-mudde-recipe.jpg"
        ),

        FoodItem(
            "Chicken Curry",
            "Spicy homemade curry",
            "₹220",
            "4.9",
            "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcR2hY23iTa2KYCPCkNWsk-AhAMbE4sqKLfAFQ&s"
        ),

        FoodItem(
            "Rice & Sambar",
            "Healthy unlimited meals",
            "₹150",
            "4.7",
            "https://i0.wp.com/www.chitrasfoodbook.com/wp-content/uploads/2018/03/cabbage-sambar-recipe.jpg?ssl=1"
        ),

        FoodItem(
            "Organic Salad",
            "Farm fresh vegetables",
            "₹100",
            "4.6",
            "https://www.simplyorganic.com/media/recipe/resized/520x520/wysiwyg/tmp/christmas-salad-thumbnail.jpg"
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFF0F172A),
                        Color(0xFF1E293B)
                    )
                )
            )
    ) {

        LazyColumn(
            modifier = Modifier.padding(20.dp)
        ) {

            item {

                Text(
                    text = "🍽 Today's Menu",
                    color = Color.White,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Fresh organic homemade foods",
                    color = Color.LightGray,
                    fontSize = 16.sp
                )

                Spacer(modifier = Modifier.height(24.dp))
            }

            itemsIndexed(foods) { _, food ->

                FoodCard(
                    food = food,
                    onOrder = {

                        showDialog = true
                    }
                )
            }

            item {

                Spacer(modifier = Modifier.height(30.dp))
            }
        }

        // SUCCESS MESSAGE

        if (showDialog) {

            AlertDialog(

                onDismissRequest = {

                    showDialog = false
                },

                confirmButton = {

                    Button(
                        onClick = {

                            showDialog = false
                        }
                    ) {

                        Text("OK")
                    }
                },

                icon = {

                    Icon(
                        imageVector =
                            Icons.Default.CheckCircle,
                        contentDescription = null,
                        tint = Color.Green,
                        modifier = Modifier.size(48.dp)
                    )
                },

                title = {

                    Text(
                        text = "Order Successful 🎉"
                    )
                },

                text = {

                    Text(
                        text =
                            "Your food order placed successfully."
                    )
                }
            )
        }
    }
}

@Composable
fun FoodCard(
    food: FoodItem,
    onOrder: () -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF1E293B)
        )
    ) {

        Column {

            // FOOD IMAGE

            AsyncImage(
                model = food.image,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
            )

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Column(
                        modifier = Modifier.weight(1f)
                    ) {

                        Text(
                            text = food.name,
                            color = Color.White,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(
                            modifier = Modifier.height(6.dp)
                        )

                        Text(
                            text = food.desc,
                            color = Color.LightGray
                        )
                    }

                    Icon(
                        imageVector =
                            Icons.Default.Favorite,
                        contentDescription = null,
                        tint = Color.Red
                    )
                }

                Spacer(modifier = Modifier.height(18.dp))

                Row(
                    horizontalArrangement =
                        Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment =
                        Alignment.CenterVertically
                ) {

                    Column {

                        Text(
                            text = food.price,
                            color = Color(0xFFFFB347),
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "⭐ ${food.rating}",
                            color = Color.LightGray
                        )
                    }

                    Button(
                        onClick = {

                            onOrder()
                        },
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor =
                                Color(0xFFFF6B35)
                        )
                    ) {

                        Icon(
                            Icons.Default.ShoppingCart,
                            contentDescription = null
                        )

                        Spacer(
                            modifier = Modifier.width(8.dp)
                        )

                        Text("Order")
                    }
                }
            }
        }
    }
}