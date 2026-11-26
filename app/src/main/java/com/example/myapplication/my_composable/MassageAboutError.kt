package com.example.myapplication.my_composable

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.view_models.ResponseViewModel
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape


@Composable
fun MassageAboutError(error: String,responseVM: ResponseViewModel?=null){
    val topPadding= Modifier.padding(top=20.dp)
    Column(horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier) {
        AppText(error, modifier = topPadding)
        if (responseVM!=null){
            Button(shape = RoundedCornerShape(8.dp),onClick = {
                responseVM?.reloadShows()
                responseVM?.setSearch("")
            },modifier=topPadding) {
                AppText("Спробуйте щераз")
            }
        }
    }
}