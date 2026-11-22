
package com.example.spendwise_uionly.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview
@Composable
fun FAB() {

    var openDialog by remember {
        mutableStateOf(false)
    }

    val context = LocalContext.current

    FloatingActionButton(
        onClick = {
            openDialog = true
        },
        containerColor = Color(0xFFFF8C42),
        contentColor = Color.White
    ) {
        Icon(
            imageVector = Icons.Default.Add,
            contentDescription = "Add"
        )
    }

    if (openDialog) {
        AlertDialog(
            onDismissRequest = {
                openDialog = false
            },

            title = {
                Text(text = "Add New Item")
            },

            text = {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(40.dp)
                        .background(
                            color = Color(0xFFF3F1F1),
                            shape = RoundedCornerShape(16.dp)
                        )
                        .padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Add",
                        tint = Color(0xFF86869E),
                        modifier = Modifier.size(24.dp)
                    )
                }
            },

            confirmButton = {
                Button(
                    onClick = {
                        Toast.makeText(
                            context,
                            "Item Added Successfully",
                            Toast.LENGTH_SHORT
                        ).show()

                        openDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Green,
                        contentColor = Color.White
                    )
                ) {
                    Text(text = "Add")
                }
            },

            dismissButton = {
                Button(
                    onClick = {
                        openDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.LightGray,
                        contentColor = Color.DarkGray
                    )
                ) {
                    Text(text = "Cancel")
                }
            },

            containerColor = Color.White,
            titleContentColor = Color.DarkGray,
            textContentColor = Color.DarkGray
        )
    }
}
