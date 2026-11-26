package com.example.myapplication.my_composable

import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import com.example.myapplication.my_packets.Show
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.view_models.SelectedViewModel
import androidx.compose.material3.ButtonDefaults

@Composable
fun Card(show:Show, selectedVM: SelectedViewModel= viewModel(), modifier:Modifier=Modifier, onClick:()->Unit){
	Column(verticalArrangement=Arrangement.spacedBy(10.dp),modifier=modifier.background(color= MaterialTheme.colorScheme.primary,
										shape=RoundedCornerShape(30.dp)).padding(20.dp)
							.fillMaxWidth(0.95f)
							.clickable{
								onClick()
							}){
		CardsContent(show=show, modifier = Modifier.padding(top=20.dp))
		Button(colors = ButtonDefaults.buttonColors(
			containerColor = MaterialTheme.colorScheme.secondary,
		),shape = RoundedCornerShape(8.dp),onClick = {
			if(show.id in selectedVM.selectedShows){
				selectedVM.removeSelectedShow(show.id)
			}else{
				selectedVM.addSelectedShow(show.id)
			}
		}) {
			AppText(if(show.id in selectedVM.selectedShows) "Вилучити зі списку обраних" else "Обрати")
		}
	}
}