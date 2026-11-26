package com.example.myapplication.my_composable


import androidx.compose.runtime.Composable
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.view_models.CardsViewModel

@Composable
fun Filters(modifier:Modifier=Modifier,vm: CardsViewModel = viewModel()){
	val scroll=rememberScrollState()

	val genres=listOf(
			"All",
	    	"Action",
	        "Adventure",
	        "Anime",
	        "Comedy",
	        "Crime",
	        "Drama",
	        "Espionage",
	        "Family",
	        "Fantasy",
	        "History",
	        "Horror",
	        "Legal",
	        "Medical",
	        "Music",
	        "Mystery",
	        "Romance",
	        "Science-Fiction",
	        "Sports",
	        "Supernatural",
	        "Thriller",
	        "War",
	        "Western",
	)

	Row(modifier=modifier.padding(start = 10.dp).horizontalScroll(scroll),
		horizontalArrangement=Arrangement.spacedBy(10.dp)){
		for(genre in genres){
			Button(onClick={vm.setCardsState(filter = genre)},shape = RoundedCornerShape(8.dp),colors = ButtonDefaults.buttonColors(
				containerColor = if(vm.cardsState.filter==genre) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.primary
			)){
				AppText(genre)
			}
		}
	}
}