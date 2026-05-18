package com.example.homestayapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class InquiryItem(
    val name: String,
    val msg: String,
    val time: String,
    val status: String
)

@Composable
fun InquiryScreen() {

    var dialogMessage by remember {
        mutableStateOf("")
    }

    var showDialog by remember {
        mutableStateOf(false)
    }

    val inquiries = listOf(

        InquiryItem(
            "Rahul",
            "Room available for weekend?",
            "2 min ago",
            "Online"
        ),

        InquiryItem(
            "Sneha",
            "Campfire available tonight?",
            "10 min ago",
            "Online"
        ),

        InquiryItem(
            "Arjun",
            "Nearby waterfall location?",
            "25 min ago",
            "Offline"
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
                    text = "📩 Traveler Inquiries",
                    color = Color.White,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Realtime customer messages",
                    color = Color.LightGray,
                    fontSize = 16.sp
                )

                Spacer(modifier = Modifier.height(24.dp))
            }

            itemsIndexed(inquiries) { _, inquiry ->

                InquiryCard(
                    inquiry = inquiry,

                    onCall = {

                        dialogMessage =
                            "Calling ${inquiry.name}..."

                        showDialog = true
                    },

                    onReply = {

                        dialogMessage =
                            "Reply sent to ${inquiry.name}"

                        showDialog = true
                    }
                )
            }

            item {

                Spacer(modifier = Modifier.height(30.dp))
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
                        text = "Success 🎉"
                    )
                },

                text = {

                    Text(
                        text = dialogMessage
                    )
                }
            )
        }
    }
}

@Composable
fun InquiryCard(
    inquiry: InquiryItem,
    onCall: () -> Unit,
    onReply: () -> Unit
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

        Column(
            modifier = Modifier.padding(20.dp)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                // PROFILE

                Surface(
                    shape = CircleShape,
                    color = Color(0xFFFF6B35),
                    modifier = Modifier.size(60.dp)
                ) {

                    Box(
                        contentAlignment = Alignment.Center
                    ) {

                        Icon(
                            imageVector =
                                Icons.Default.Person,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(30.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {

                    Text(
                        text = inquiry.name,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp
                    )

                    Spacer(
                        modifier = Modifier.height(4.dp)
                    )

                    Text(
                        text = inquiry.msg,
                        color = Color.LightGray
                    )

                    Spacer(
                        modifier = Modifier.height(6.dp)
                    )

                    Row(
                        verticalAlignment =
                            Alignment.CenterVertically
                    ) {

                        Surface(
                            shape = CircleShape,
                            color =
                                if (inquiry.status == "Online")
                                    Color.Green
                                else
                                    Color.Gray,
                            modifier = Modifier.size(10.dp)
                        ) {}

                        Spacer(
                            modifier = Modifier.width(6.dp)
                        )

                        Text(
                            text =
                                "${inquiry.status} • ${inquiry.time}",
                            color = Color.Gray,
                            fontSize = 12.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(22.dp))

            Row {

                Button(
                    onClick = {

                        onCall()
                    },
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor =
                            Color(0xFFFF6B35)
                    )
                ) {

                    Icon(
                        Icons.Default.Call,
                        contentDescription = null
                    )

                    Spacer(
                        modifier = Modifier.width(8.dp)
                    )

                    Text("Call")
                }

                Spacer(modifier = Modifier.width(12.dp))

                OutlinedButton(
                    onClick = {

                        onReply()
                    },
                    shape = RoundedCornerShape(14.dp)
                ) {

                    Icon(
                        Icons.Default.Email,
                        contentDescription = null
                    )

                    Spacer(
                        modifier = Modifier.width(8.dp)
                    )

                    Text("Reply")
                }
            }
        }
    }
}