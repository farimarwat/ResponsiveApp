package com.farimarwat.adaptivetutorial.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.farimarwat.adaptivetutorial.model.User

@Composable
fun UserHeader(
    user: User,
    expansionProgress: Float
) {
    if (expansionProgress > 0.5f) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            UserImage(user, 100.dp * expansionProgress)
            Spacer(modifier = Modifier.height(8.dp))
            Text(user.name)
            Text(user.email)
        }
    } else {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            UserImage(user, 64.dp + (36.dp * expansionProgress)) // smooth size
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(user.name)
                Text(user.email)
            }
        }
    }
}


@Composable
private fun UserImage(user: User, size: Dp) {
    Image(
        painter = painterResource(id = user.imageRes),
        contentDescription = "User Profile",
        modifier = Modifier
            .size(size)
            .clip(CircleShape)
            .background(Color.Gray)
    )
}
