package com.example.spendwise_uionly.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.spendwise_uionly.R

@Composable
fun loginsc(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(color = Color.White)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 16.dp),
    ) {
        Text(
            text = "Welcome Back!",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF272140)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.graph),
                contentDescription = "Spends Graph",
                modifier = Modifier.size(240.dp)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Your Spends this month : 897.29$",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF272140)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Food & Drinks : 70%", fontSize = 15.sp, color = Color(0xFF4A4A68))
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = "Gifts : 10%", fontSize = 15.sp, color = Color(0xFF4A4A68))
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = "Transport : 5%", fontSize = 15.sp, color = Color(0xFF4A4A68))
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = "Home & Utilities : 4%", fontSize = 15.sp, color = Color(0xFF4A4A68))
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = "Home & Personalities : 1%", fontSize = 15.sp, color = Color(0xFF4A4A68))
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = "Clothing : 7%", fontSize = 15.sp, color = Color(0xFF4A4A68))

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
@Preview(showBackground = true)
fun prev() {
    loginsc()
}
