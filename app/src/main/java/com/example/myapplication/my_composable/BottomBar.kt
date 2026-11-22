package com.example.myapplication.my_composable

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.VideoLibrary
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.navigation.NavController
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.myapplication.my_packets.NavigateButton

@Composable
fun BottomBar(navController: NavController){
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val buttons=listOf<NavigateButton>(
        NavigateButton("cards",Icons.Default.Home,"Головна"),
        NavigateButton("settings",Icons.Default.Settings,"Налаштування"),
        NavigateButton("favorites",Icons.Default.VideoLibrary,"Обрані")
    )
    NavigationBar{
        for(button in buttons){
            NavigationBarItem(
                selected = button.path==currentRoute,
                onClick = {
                    navController.navigate(button.path){
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon={
                    Icon(
                        imageVector = button.icon,
                        contentDescription = button.description
                    )
                }
            )
        }
    }
}