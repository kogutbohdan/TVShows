package com.example.myapplication.my_composable

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.myapplication.my_packets.Show
import com.example.myapplication.view_models.CardsViewModel
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.TextField
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.collectAsState
import com.example.myapplication.view_models.ResponseViewModel
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import com.example.myapplication.view_models.SelectedViewModel
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.ui.graphics.Color

@Composable
fun Cards(
	modifier: Modifier = Modifier,
	vm: CardsViewModel = viewModel(),
	responseVM: ResponseViewModel = viewModel(),
	selectedVM: SelectedViewModel= viewModel(),
	navControler: NavHostController,
	actionWithShow:(shows:List<Show>)-> List<Show> ={shows->shows}
){
	var isRefreshing by remember {
		mutableStateOf(false)
	}

	LaunchedEffect(responseVM.responseState.response, vm.cardsState.filter){
		Log.d("TVShow",(vm.cardsState.filter=="Favorites").toString())
		if(vm.cardsState.filter!="All" && vm.cardsState.filter!="Favorites"){
			vm.setCardsState(
                shows = responseVM.responseState.response?.filter {
                    vm.cardsState.filter in it.genres
                }
            )
		}else{
			vm.setCardsState(shows=responseVM.responseState.response)
		}
	}

	val search by responseVM.searchState.collectAsState()

	Column(modifier=modifier,horizontalAlignment=Alignment.CenterHorizontally,verticalArrangement=Arrangement.spacedBy(16.dp)){
		Filters(vm=vm)
		if(vm.cardsState.search){
			TextField(value=search,placeholder = {
					Text(
						text = "Search...",
						color = MaterialTheme.colorScheme.tertiary
					)
			    },
				onValueChange = {
					responseVM.setSearch(it)
					vm.setCardsState(
						isShowsNull = true
					)
				}, colors = TextFieldDefaults.colors(
					focusedContainerColor = Color.Transparent,
					unfocusedContainerColor = Color.Transparent,
					focusedIndicatorColor = MaterialTheme.colorScheme.surface,
					unfocusedIndicatorColor = MaterialTheme.colorScheme.tertiary,
					cursorColor = MaterialTheme.colorScheme.surface
				))
		}
		PullToRefreshBox(
			isRefreshing=isRefreshing,
			onRefresh = {
				isRefreshing=true
				vm.setCardsState(
					isShowsNull = true
				)
				responseVM.reloadShows(onComplete = {
					isRefreshing=false
				})
			}
		) {
			LazyColumn(horizontalAlignment=Alignment.CenterHorizontally,
				verticalArrangement=Arrangement.spacedBy(16.dp),
				modifier=Modifier.fillMaxWidth()){
				val shows=actionWithShow(vm.cardsState.shows?:emptyList())
				if(vm.cardsState.shows!=null && isRefreshing==false && vm.cardsState.shows?.isEmpty() != true && shows.isEmpty()!=true){
					items(items=shows,
						key={show->show.id}){ show->
						Card(show,onClick={
							navControler.navigate("show/${show.id}")
						}, selectedVM = selectedVM)
					}
				}else if(vm.cardsState.shows!=null && isRefreshing==false && vm.cardsState.shows?.isEmpty() != true && shows.isEmpty()==true){
					item {
						MassageAboutError("Обраних серялів немає")
					}
				}else if (vm.cardsState.shows?.isEmpty() == true){
					item{
						MassageAboutError("Серялів немає",responseVM)
					}
				}else if(responseVM.responseState.error!=null){
					item{
						MassageAboutError(responseVM.responseState.error!!,responseVM)
					}
				}else{
					item{
						AppText("Почекайте...")
					}
				}
				//Card(Show(1,"","English","Move",Rating(28.0),arrayOf("1","2","3"),"running","2026"))
			}
		}
	}
}


