package com.example.spendwise_uionly.screens

import androidx.compose.foundation.Image
import com.example.spendwise_uionly.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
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


@Composable
fun loginsc(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(color = Color.White)
            .padding(horizontal = 16.dp),
    ) {
        Row(modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        )
        {
          Icon(imageVector = Icons.Default.Menu,
              contentDescription = "Menu",
              tint=Color(color = 0xFF000000),
              modifier = Modifier.size(24.dp)
              )
            Spacer(modifier = modifier.height(4.dp))
        }
        Text(
            text="Welcome Back!",
            fontSize = 39.sp,
            fontWeight = FontWeight.Bold,
        )
        Spacer(modifier = modifier.height(40.dp))
        Image(
            painter = painterResource(id = R.drawable.graph),
            contentDescription = null,
            modifier = modifier.size(300.dp)
        )
        Spacer(modifier = modifier.height(40.dp))
        Text(
            text="Your Spends this month : 897.29$",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF272140),
        )
        Spacer(modifier = modifier.height(20.dp))
        Text(
            text = "Food & Drinks : 70%"
        )
        Spacer(modifier = modifier.height(5.dp))
        Text(
            text="Gifts : 10%"
        )
        Spacer(modifier = modifier.height(5.dp))
        Text(
            text = "Transport : 5%"
        )
        Spacer(modifier = modifier.height(5.dp))
        Text(
            text = "Home & Utilities : 4%"
        )
        Spacer(modifier = modifier.height(5.dp))
        Text(
            text = "Home & Personalities : 1%"
        )
        Spacer(modifier = modifier.height(5.dp))
        Text(
            text = "Clothing : 7%"
        )
        Spacer(modifier = modifier.height(40.dp))
        Button(onClick = { /*TODO*/ },
            modifier = modifier
                .fillMaxWidth()
                .height(56.dp),
            colors= ButtonDefaults.buttonColors(containerColor = Color(0xFFFF8C42))) {
            Text(text = "Add Expense", fontSize = 16.sp, fontWeight = FontWeight.Medium, color = Color.White

            )
        }
        Spacer(modifier = modifier.height(20.dp))
        Text(
            text = " || Add Money                                                                                                                                                || Add Salary                                          || Add AutoPay                                                                                               || Add Bank to Fetch"
        )
    }
}

@Composable
@Preview
fun prev(modifier: Modifier = Modifier) {
    loginsc()
}