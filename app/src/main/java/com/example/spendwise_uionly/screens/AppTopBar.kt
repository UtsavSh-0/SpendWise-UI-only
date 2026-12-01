package com.example.spendwise_uionly.screens


import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.DrawerState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)

@Composable
fun AppTopBar(drawerState: DrawerState) {
    val scope=rememberCoroutineScope()
    TopAppBar(
        title={Text(text="SpendWise",
            fontWeight = FontWeight.Bold,
            )},
        navigationIcon={
            IconButton(onClick={
                scope.launch{
                    drawerState.open()
                }
            }){
                Icon(imageVector= Icons.Default.Menu,
                    contentDescription="Menu")
            }
        },
        actions={
            IconButton(onClick={}){
                Icon(imageVector = Icons.Default.Search,
                    contentDescription = "Search"
                    )
            }
            IconButton(onClick={}){
                Icon(imageVector = Icons.Default.MoreVert,
                    contentDescription = "MoreVert"
                )
            }
        },
        colors= TopAppBarDefaults.topAppBarColors(
            containerColor=Color.White,
            titleContentColor=Color.Black,
            navigationIconContentColor=Color.Black,
            actionIconContentColor = Color.Black
        )

    )
}
