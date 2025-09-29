package com.example.composeapplication.presentation.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.composeapplication.R
import com.example.composeapplication.domain.model.Post
import com.example.composeapplication.presentation.screens.components.EmptyContent
import com.example.composeapplication.presentation.screens.components.ProgressIndicator

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel(),
    onMoveButtonClick: () -> Unit
) {
    val state by viewModel.state.collectAsState()
    val items by state.list.collectAsState(emptyList())

    LaunchedEffect(Unit) {
        viewModel.getPostsFromApi()
    }

    LaunchedEffect(state.list) {
        viewModel.getPostsFromDataBase()
    }

    when (state.isLoading) {
        true -> ProgressIndicator()
        false -> if (items.isEmpty()) {
            EmptyContent()
        } else {
            ItemsContent(
                items = items,
                onFavouriteItemClick = viewModel::onFavouriteItemClick
            )
        }
    }
}

@Composable
fun ItemsContent(
    items: List<Post>,
    shouldShowFavIcon: Boolean = true,
    onItemClick: ((String, String) -> Unit)? = null,
    onFavouriteItemClick: ((Post) -> Unit)? = null,
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        LazyColumn {
            items(items) { item ->
                Column(
                    modifier = Modifier.clickable {
                        onItemClick?.invoke(item.title, item.body)
                    }
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        ItemContent(item = item)
                        if (shouldShowFavIcon) {
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(end = 16.dp),
                                contentAlignment = Alignment.CenterEnd
                            ) {
                                Icon(
                                    modifier = Modifier
                                        .clickable {
                                            onFavouriteItemClick?.invoke(item)
                                        },
                                    painter = painterResource(
                                        if (item.isFavourite) {
                                            R.drawable.ic_star_selected
                                        } else {
                                            R.drawable.ic_star_not_selected
                                        }
                                    ),
                                    contentDescription = null
                                )
                            }
                        }
                    }
                    HorizontalDivider(modifier = Modifier.fillMaxWidth())
                }
            }
        }
    }
}

@Composable
fun ItemContent(
    item: Post,
) {
    Column(
        modifier = Modifier
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = item.title,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp
        )
        Text(
            text = item.body,
            fontSize = 14.sp,
            color = Color.DarkGray
        )
        Spacer(modifier = Modifier.height(16.dp))
    }
}