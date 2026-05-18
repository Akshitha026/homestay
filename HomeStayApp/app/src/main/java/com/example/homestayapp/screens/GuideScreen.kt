package com.example.homestayapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Map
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

data class PlaceItem(
    val name: String,
    val distance: String,
    val rating: String,
    val image: String,
    val desc: String
)

@Composable
fun GuideScreen() {

    var showDialog by remember {
        mutableStateOf(false)
    }

    val places = listOf(

        PlaceItem(
            "Hidden Waterfall",
            "3 KM Trek",
            "4.9",
            "https://images.stockcake.com/public/b/0/d/b0d1f5b2-1279-42e5-8739-3ee8ff9c712f_large/enchanting-forest-waterfall-stockcake.jpg",
            "Beautiful waterfall inside forest"
        ),

        PlaceItem(
            "Sunset Point",
            "5 KM Hill View",
            "4.8",
            "https://hblimg.mmtcdn.com/content/hubble/img/additionalttdimages/mmt/activities/m_Sunset_Point_Kanyakumari_1_l_431_640.jpg",
            "Amazing sunset valley viewpoint"
        ),

        PlaceItem(
            "Coffee Plantation",
            "2 KM Walk",
            "4.7",
            "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQEzxciVOmj37gpKeNJNn9_vfSsEAAoaPRtWA&s",
            "Fresh coffee estate experience"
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
                    text = "🌿 Local Guide",
                    color = Color.White,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Explore nearby tourist attractions",
                    color = Color.LightGray,
                    fontSize = 16.sp
                )

                Spacer(modifier = Modifier.height(24.dp))
            }

            itemsIndexed(places) { _, place ->

                PlaceCard(
                    place = place,
                    onExplore = {

                        showDialog = true
                    }
                )
            }

            item {

                Spacer(modifier = Modifier.height(30.dp))
            }
        }

        // SUCCESS POPUP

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
                        text = "Trip Added 🎉"
                    )
                },

                text = {

                    Text(
                        text =
                            "Tourist place added to your trip successfully."
                    )
                }
            )
        }
    }
}

@Composable
fun PlaceCard(
    place: PlaceItem,
    onExplore: () -> Unit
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

            // PLACE IMAGE

            AsyncImage(
                model = place.image,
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
                            text = place.name,
                            color = Color.White,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(
                            modifier = Modifier.height(6.dp)
                        )

                        Text(
                            text = place.desc,
                            color = Color.LightGray
                        )
                    }

                    Icon(
                        imageVector =
                            Icons.Default.LocationOn,
                        contentDescription = null,
                        tint = Color(0xFFFFB347)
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
                            text = place.distance,
                            color = Color(0xFFFFB347),
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "⭐ ${place.rating}",
                            color = Color.LightGray
                        )
                    }

                    Button(
                        onClick = {

                            onExplore()
                        },
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor =
                                Color(0xFFFF6B35)
                        )
                    ) {

                        Icon(
                            Icons.Default.Map,
                            contentDescription = null
                        )

                        Spacer(
                            modifier = Modifier.width(8.dp)
                        )

                        Text("Explore")
                    }
                }
            }
        }
    }
}