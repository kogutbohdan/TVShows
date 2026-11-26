package com.example.myapplication.my_composable

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.myapplication.view_models.CardsViewModel
import androidx.compose.material3.TopAppBarDefaults

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WrapperComposable(children: @Composable (innerPadding: PaddingValues)->Unit, backbutton: Boolean=false,home: Boolean=true,navController: NavController,cardsVM: CardsViewModel= viewModel()){
    Scaffold(modifier = Modifier.fillMaxSize().fillMaxHeight(),
        containerColor = MaterialTheme.colorScheme.background,
        topBar={
        TopAppBar(
            title={
                AppText("TVShow", style= MaterialTheme.typography.headlineLarge)
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.background,
            ),
            navigationIcon = {
                if (backbutton) {
                    IconButton(onClick = {
                        navController.popBackStack()
                    }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBackIosNew,
                            contentDescription = "Назад",
                            tint= MaterialTheme.colorScheme.tertiary
                        )
                    }
                }
            } ,
            actions = {
                if(home){
                    IconButton(onClick = {
                        cardsVM.setCardsState(search = !cardsVM.cardsState.search)
                    }) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Пошук",
                            tint= MaterialTheme.colorScheme.tertiary
                        )
                    }
                }
            }
        )
    }, bottomBar = { BottomBar(navController) }) { innerPadding -> children(innerPadding)}
}