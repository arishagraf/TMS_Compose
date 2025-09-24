package com.example.composeapplication.presentation.screens.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AppToolBar(
    onMoveBackClick: () -> Unit,
    title: String,
) {
    Row {
        Icon(
            modifier = Modifier.clickable {
                onMoveBackClick()
            },
            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = null,
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = title
        )
    }
}