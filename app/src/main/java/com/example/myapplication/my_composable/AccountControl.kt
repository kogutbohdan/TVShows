package com.example.myapplication.my_composable

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.myapplication.my_packets.RetrofitInstance


@Composable
fun AccountControl(modifier: Modifier=Modifier){
    if(!RetrofitInstance.hasCookie()){
        RegisterForm(modifier=modifier)
    }else{
        ProfileScreen(modifier=modifier)
    }
}