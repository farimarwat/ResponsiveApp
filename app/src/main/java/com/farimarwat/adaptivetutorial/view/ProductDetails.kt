package com.farimarwat.adaptivetutorial.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.rememberAsyncImagePainter
import com.farimarwat.adaptivetutorial.MainActivityViewModel
import com.farimarwat.adaptivetutorial.R
import com.farimarwat.adaptivetutorial.model.Product
import com.farimarwat.adaptivetutorial.navigation.Screen
import timber.log.Timber

@Composable
fun ProductDetails(windowSizeClass: WindowWidthSizeClass,viewModel: MainActivityViewModel, backStack: SnapshotStateList<Screen>) {
    val product by viewModel.selectedProduct.collectAsStateWithLifecycle()
    Timber.i("Window: $windowSizeClass")

    product?.let {
        Column(modifier = Modifier.fillMaxSize()) {

            // Back icon
            IconButton(
                onClick = { backStack.removeLastOrNull() },
                modifier = Modifier.padding(16.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back"
                )
            }
            if(windowSizeClass == WindowWidthSizeClass.Expanded){
                Row{
                    // Responsive product view
                    BoxWithConstraints(
                        modifier = Modifier.weight(0.5f)
                            .fillMaxHeight(),
                        contentAlignment = Alignment.Center
                    ) {
                        val imageWidth = maxWidth * 0.9f
                        val imageHeight = imageWidth * 0.6f
                        // Product image
                        Image(
                            painter = rememberAsyncImagePainter(model = it.image),
                            contentDescription = "Product Image",
                            modifier = Modifier
                                .width(imageWidth)
                                .height(imageHeight)
                                .padding(16.dp)
                                .clip(RoundedCornerShape(16.dp)),
                            contentScale = ContentScale.Crop
                        )
                    }
                    Column(
                        modifier = Modifier.weight(0.5f)
                            .fillMaxHeight(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        // Title
                        Text(
                            text = it.title,
                            style = MaterialTheme.typography.titleMedium,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                        )

                        // Price
                        Text(
                            text = "$${it.price}",
                            style = MaterialTheme.typography.titleLarge,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )

                        // Description
                        Text(
                            text = it.description,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier
                                .padding(horizontal = 16.dp)
                                .fillMaxWidth(),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            } else {
                // Responsive product view
                BoxWithConstraints(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.TopCenter
                ) {
                    val imageWidth = maxWidth * 0.8f
                    val imageHeight = imageWidth * 0.6f

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        // Product image
                        Image(
                            painter = rememberAsyncImagePainter(model = it.image),
                            contentDescription = "Product Image",
                            modifier = Modifier
                                .width(imageWidth)
                                .height(imageHeight)
                                .padding(16.dp)
                                .clip(RoundedCornerShape(16.dp)),
                            contentScale = ContentScale.Crop
                        )

                        // Title
                        Text(
                            text = it.title,
                            style = MaterialTheme.typography.titleMedium,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                        )

                        // Price
                        Text(
                            text = "$${it.price}",
                            style = MaterialTheme.typography.titleLarge,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )

                        // Description
                        Text(
                            text = it.description,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier
                                .padding(horizontal = 16.dp)
                                .fillMaxWidth(),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

        }
    }
}
