package com.example.spendwise_uionly.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DrawerContent(modifier: Modifier = Modifier) {
    ModalDrawerSheet{
        Text(
            text="SpendWise-UI",
            modifier=Modifier.padding(16.dp),
            style=MaterialTheme.typography.headlineSmall
        )
        HorizontalDivider()
        NavigationDrawerItem(
            label={Text("Home")},
            selected=false,
            onClick = {}
        )
        NavigationDrawerItem(
            label={Text("Profile")},
            selected=false,
            onClick = {}
        )
        NavigationDrawerItem(
            label={Text("Search")},
            selected=false,
            onClick = {}
        )
        NavigationDrawerItem(
            label={Text("Spends")},
            selected=false,
            onClick = {}
        )
        NavigationDrawerItem(
            label={Text("Settings")},
            selected=false,
            onClick = {}
        )

    }
}