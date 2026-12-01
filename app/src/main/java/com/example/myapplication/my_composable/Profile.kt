package com.example.myapplication.my_composable

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun ProfileScreen(modifier: Modifier=Modifier) {
    Column(modifier=modifier){
        Button(onClick = {

        }) {
            AppText("Видалити акаунт")
        }

        Button(onClick = {

        }) {
            AppText("Вийти")
        }
    }
}