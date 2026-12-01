package com.example.myapplication.my_composable

import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.VideoLibrary
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.navigation.NavController
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.myapplication.my_packets.NavigateButton
import androidx.compose.foundation.background
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.ui.graphics.Color


@Composable
fun BottomBar(navController: NavController){
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val buttons=listOf<NavigateButton>(
        NavigateButton("cards",Icons.Default.Home,"Головна"),
        NavigateButton("settings",Icons.Default.Settings,"Налаштування"),
        NavigateButton("favorites",Icons.Default.VideoLibrary,"Обрані"),
        NavigateButton("auth",Icons.Default.PersonAdd,"Вхід")
    )
    NavigationBar(
        containerColor= MaterialTheme.colorScheme.background,
        modifier= Modifier.height(120.dp)
    ){
        for(button in buttons){
            NavigationBarItem(
                modifier= Modifier.fillMaxHeight().background(
                    if (button.path==currentRoute)
                        MaterialTheme.colorScheme.surface
                    else
                        MaterialTheme.colorScheme.background
                ),
                selected = button.path==currentRoute,
                colors = NavigationBarItemDefaults.colors(
                    indicatorColor = Color.Transparent
                ),
                onClick = {
                    navController.navigate(button.path){
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon={
                    Icon(
                        imageVector = button.icon,
                        contentDescription = button.description,
                        tint= MaterialTheme.colorScheme.tertiary
                    )
                }
            )
        }
    }
}