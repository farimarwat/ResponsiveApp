package com.farimarwat.adaptivetutorial

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.ui.NavDisplay
import com.farimarwat.adaptivetutorial.model.Product
import com.farimarwat.adaptivetutorial.model.User
import com.farimarwat.adaptivetutorial.navigation.Screen
import com.farimarwat.adaptivetutorial.ui.theme.AdaptiveTutorialTheme
import com.farimarwat.adaptivetutorial.view.CompactUI
import com.farimarwat.adaptivetutorial.view.ProductDetails
import com.farimarwat.adaptivetutorial.view.ExpandedUI
import com.farimarwat.adaptivetutorial.view.MediumUI
import java.util.UUID

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AdaptiveTutorialTheme {
                val windowSizeClass = calculateWindowSizeClass(this)
                val viewModel by viewModels<MainActivityViewModel>()

                val user = User(
                    id = UUID.randomUUID().toString(),
                    name = "Farman Ullah Khan",
                    email = "farimarwat@gmail.com",
                    imageRes = R.drawable.image
                )
                LaunchedEffect(Unit) {
                    viewModel.initialize()
                }

                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(MaterialTheme.colorScheme.background)
                            .padding(innerPadding)
                    ){
                        val backStack = remember { mutableStateListOf<Screen>(Screen.ListScreen) }
                        NavDisplay(
                            backStack = backStack, onBack = { backStack.removeLastOrNull() },
                            entryProvider = { key ->
                                when(key){
                                    Screen.ListScreen -> NavEntry(key){ ProductList(viewModel,windowSizeClass.widthSizeClass,user, backStack)}
                                    is Screen.DetailScreen -> NavEntry(key){ ProductDetails(windowSizeClass.widthSizeClass,viewModel,backStack) }
                                }
                            }
                        )

                    }
                }
            }
        }
    }
}

@Composable
fun ProductList(viewModel: MainActivityViewModel, windowSizeClass: WindowWidthSizeClass, user: User, backStack: SnapshotStateList<Screen>) {
    val list by viewModel.products.collectAsStateWithLifecycle()
    when (windowSizeClass) {
        WindowWidthSizeClass.Compact -> CompactUI(list, user){
            viewModel.selectProduct(it.id)
            backStack.add(Screen.DetailScreen)
        }
        WindowWidthSizeClass.Medium -> MediumUI(list,user){
            viewModel.selectProduct(it.id)
            backStack.add(Screen.DetailScreen)
        }
        WindowWidthSizeClass.Expanded -> ExpandedUI(list,user){
            viewModel.selectProduct(it.id)
            backStack.add(Screen.DetailScreen)
        }
    }
}