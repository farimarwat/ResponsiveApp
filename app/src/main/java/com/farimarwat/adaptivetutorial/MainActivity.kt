package com.farimarwat.adaptivetutorial

import android.os.Bundle
import android.view.WindowManager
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
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.window.layout.DisplayFeature
import androidx.window.layout.FoldingFeature
import androidx.window.layout.WindowInfoTracker
import androidx.window.layout.WindowLayoutInfo
import com.farimarwat.adaptivetutorial.model.Product
import com.farimarwat.adaptivetutorial.model.User
import com.farimarwat.adaptivetutorial.ui.theme.AdaptiveTutorialTheme
import com.farimarwat.adaptivetutorial.view.CompactUI
import com.farimarwat.adaptivetutorial.view.ExpandedUI
import com.farimarwat.adaptivetutorial.view.MediumUI
import org.koin.androidx.compose.navigation.koinNavViewModel
import timber.log.Timber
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

                val list by viewModel.products.collectAsStateWithLifecycle()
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
                        AdaptiveApp(list,windowSizeClass.widthSizeClass,user)
                    }
                }
            }
        }
    }
}

@Composable
fun AdaptiveApp(list:List<Product>, windowSizeClass: WindowWidthSizeClass, user: User) {
    when (windowSizeClass) {
        WindowWidthSizeClass.Compact -> CompactUI(list, user)
        WindowWidthSizeClass.Medium -> MediumUI(list,user)
        WindowWidthSizeClass.Expanded -> ExpandedUI(list,user)
    }
}