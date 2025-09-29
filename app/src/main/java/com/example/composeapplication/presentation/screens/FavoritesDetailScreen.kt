package com.example.composeapplication.presentation.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.composeapplication.R
import com.example.composeapplication.presentation.screens.components.AppToolBar
import com.example.composeapplication.presentation.screens.utlis.space_0_50
import com.example.composeapplication.presentation.screens.utlis.space_1_50
import com.example.composeapplication.presentation.screens.utlis.space_2

@Composable
fun FavoritesDetailScreen(
    title: String,
    description: String,
    onMoveBackClick: () -> Unit,
) {
    Column {
        AppToolBar(
            onMoveBackClick = onMoveBackClick,
            title = stringResource(R.string.favourite_details_screen_title)
        )
        Column(
            modifier = Modifier.padding(space_2 + space_0_50),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(60.dp))
            Image(
                modifier = Modifier.size(200.dp),
                painter = painterResource(R.drawable.ic_joke),
                contentDescription = null,
            )
            Spacer(modifier = Modifier.height(40.dp))
            Text(
                text = title,
                fontSize = 24.sp
            )
            Spacer(modifier = Modifier.height(space_2 + space_0_50))
            Text(
                text = description,
                fontSize = 20.sp,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(space_1_50.times(4)))
            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = onMoveBackClick
            ) {
                Text(text = "move back")
            }
        }
    }
}