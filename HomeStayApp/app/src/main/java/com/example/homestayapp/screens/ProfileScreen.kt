package com.example.homestayapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Home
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

@Composable
fun ProfileScreen() {

    var showDialog by remember {
        mutableStateOf(false)
    }

    val roomImages = listOf(

        "https://expressinnindia.com/wp-content/uploads/2024/07/Freesia-God-23.jpg",
        "https://images.pexels.com/photos/34559240/pexels-photo-34559240/free-photo-of-luxury-hotel-room-with-modern-design-in-dubai.jpeg?auto=compress&cs=tinysrgb&dpr=1&w=500",
        "https://images.unsplash.com/photo-1611892440504-42a792e24d32?fm=jpg&q=60&w=3000&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8Mnx8aG90ZWwlMjByb29tfGVufDB8fDB8fHww",
        "https://static.vecteezy.com/system/resources/thumbnails/032/489/231/small/embracing-opulence-in-a-hotel-room-with-a-large-window-generative-ai-photo.jpg"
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

        LazyColumn {

            item {

                // MAIN IMAGE

                AsyncImage(
                    model = roomImages[0],
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(280.dp)
                )

                Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    Text(
                        text = "🏡 Coorg Luxury Stay",
                        color = Color.White,
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Premium Nature Homestay",
                        color = Color.LightGray,
                        fontSize = 18.sp
                    )

                    Spacer(modifier = Modifier.height(22.dp))

                    // STATS

                    Row(
                        horizontalArrangement =
                            Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {

                        LiveCard("⭐", "4.9")
                        LiveCard("🛏", "12 Rooms")
                        LiveCard("👥", "230+")
                    }

                    Spacer(modifier = Modifier.height(28.dp))

                    // ROOM GALLERY

                    Text(
                        text = "Room Gallery",
                        color = Color.White,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    LazyRow {

                        items(roomImages) { image ->

                            AsyncImage(
                                model = image,
                                contentDescription = null,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .padding(end = 14.dp)
                                    .width(250.dp)
                                    .height(170.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(30.dp))

                    // FEATURES

                    FeatureCard(
                        "Luxury Rooms",
                        "Mountain facing balcony rooms"
                    )

                    FeatureCard(
                        "Organic Food",
                        "Fresh homemade traditional food"
                    )

                    FeatureCard(
                        "Campfire",
                        "Night music & campfire available"
                    )

                    Spacer(modifier = Modifier.height(30.dp))

                    // BOOK BUTTON

                    Button(
                        onClick = {

                            showDialog = true
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(60.dp),
                        shape = RoundedCornerShape(18.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor =
                                Color(0xFFFF6B35)
                        )
                    ) {

                        Icon(
                            Icons.Default.Home,
                            contentDescription = null
                        )

                        Spacer(
                            modifier = Modifier.width(10.dp)
                        )

                        Text(
                            text = "Book Room",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(28.dp))

                    // REVIEWS

                    Text(
                        text = "Guest Reviews",
                        color = Color.White,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    ReviewCard(
                        "Rahul",
                        "Amazing rooms and peaceful place."
                    )

                    ReviewCard(
                        "Sneha",
                        "Food was excellent and fresh."
                    )

                    ReviewCard(
                        "Arjun",
                        "Perfect place for family trip."
                    )

                    Spacer(modifier = Modifier.height(40.dp))
                }
            }
        }

        // SUCCESS DIALOG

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
                        text = "Booking Successful 🎉"
                    )
                },

                text = {

                    Text(
                        text =
                            "Your room has been booked successfully."
                    )
                }
            )
        }
    }
}

@Composable
fun LiveCard(
    icon: String,
    value: String
) {

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF334155)
        )
    ) {

        Column(
            modifier = Modifier.padding(
                horizontal = 22.dp,
                vertical = 16.dp
            ),
            horizontalAlignment =
                Alignment.CenterHorizontally
        ) {

            Text(
                text = icon,
                fontSize = 24.sp
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = value,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun FeatureCard(
    title: String,
    subtitle: String
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF1E293B)
        )
    ) {

        Column(
            modifier = Modifier.padding(20.dp)
        ) {

            Text(
                text = title,
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = subtitle,
                color = Color.LightGray
            )
        }
    }
}

@Composable
fun ReviewCard(
    name: String,
    review: String
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF334155)
        )
    ) {

        Column(
            modifier = Modifier.padding(18.dp)
        ) {

            Text(
                text = name,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = review,
                color = Color.LightGray
            )
        }
    }
}