package com.example.bugit.home.presentation.composables

import android.net.Uri
import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.bugit.R
import com.example.bugit.navigation.Screens
import com.example.bugit.home.data.remote.BugsListModelClass
import com.example.bugit.home.presentation.viewmodel.BugListViewModel
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState


@ExperimentalMaterial3Api
@Composable
fun Home(navController: NavController)
{
    val viewModel: BugListViewModel = hiltViewModel()
    val state by viewModel.state.collectAsState()
    val context= LocalContext.current

    var isRefreshing by remember { mutableStateOf(false) }

    var progressBarState by remember { mutableStateOf(false) }


    LaunchedEffect(state) {
        when {
            state.isLoading -> {
                progressBarState=true
            }
            state.error.isNotEmpty() -> {
                progressBarState=false
                Toast.makeText(context,state.error, Toast.LENGTH_SHORT).show()
            }
            state.response.isNotEmpty() -> {
                progressBarState=false
                Log.d("TAG","data coming from google sheets: "+state.response.get(1).name)
            }
        }
    }

    Scaffold(

        floatingActionButton = {
                androidx.compose.material3.FloatingActionButton(
                    onClick = {
                        navController.navigate(Screens.BugCreation.route)
                              },
                    contentColor = Color.White,
                    containerColor = colorResource(R.color.primary)
                    ) {
                    Icon(
                        Icons.Rounded.Add,
                        contentDescription = stringResource(id = R.string.icon_add_description),
                        modifier = Modifier.size(26.dp),
                        tint = colorResource(R.color.white)
                    )
                }
            }
    )
    { innerPadding ->

        Column (
            modifier = Modifier.padding(innerPadding).fillMaxSize().background(color = colorResource(id = R.color.background)),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally)
        {
            TopAppBar(
                modifier = Modifier.height(60.dp),
                title= {
                    Text(
                        text = stringResource(R.string.bugs_list),
                        fontWeight = FontWeight.Bold,
                        color = colorResource(R.color.white),
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = colorResource(R.color.primary),
                    titleContentColor = colorResource(R.color.white)
                )
            )
            Column()
            {

                SwipeRefresh(
                    state = rememberSwipeRefreshState(isRefreshing),
                    onRefresh = {
                        isRefreshing = true
                        viewModel.getBugsList()
                    }
                ) {

                    Box(modifier = Modifier.fillMaxSize()) {
                        SwipeRefresh(
                            state = rememberSwipeRefreshState(isRefreshing),
                            onRefresh = {
                                isRefreshing = true
                                viewModel.getBugsList()
                            }
                        ) {
                            if (state.response.isEmpty()) {
                                LazyColumn(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(16.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.Center
                                ) {
                                    item {
                                        if (state.isLoading) {
                                            CircularProgressIndicator()
                                        } else {
                                            Text("No bugs found. Pull down to refresh.", color = colorResource(R.color.text))
                                        }
                                    }
                                }
                            } else {
                                DisplayBugList(state.response, navController)
                            }

                            isRefreshing = false
                        }
                    }
                }
            }
        }


    }
}


@Composable
fun DisplayBugList(bugsList: List<BugsListModelClass>, navController: NavController) {

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        bugsList.forEach { group ->

            // 1. Section header
            item {
                Text(
                    text = group.name,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 10.dp),
                    color = colorResource(id = R.color.primary)
                )
            }

            // 2. Records inside this group
            items(group.records) { item ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            val encodedTitle = Uri.encode(item.title)
                            val encodedDescription = Uri.encode(item.description)
                            val imageUrl = item.documents.firstOrNull() ?: ""
                            val encodedImageUrl = Uri.encode(imageUrl)
                            val encodedDate = Uri.encode(item.date)

                            navController.navigate(
                                Screens.BugDetails.route +
                                        "/$encodedTitle/$encodedDescription/$encodedImageUrl/$encodedDate"
                            )
                        }
                        .padding(vertical = 8.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = colorResource(id = R.color.surface_card)
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = item.title,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = colorResource(id = R.color.text)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = item.description,
                            fontSize = 14.sp,
                            color = colorResource(id = R.color.text)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        if (item.documents.isNotEmpty()) {
                            AsyncImage(
                                model = item.documents[0],
                                contentDescription = item.description,
                                contentScale = ContentScale.Crop,
                                placeholder = painterResource(R.drawable.image_icon),
                                error = painterResource(R.drawable.error),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(200.dp)
                                    .clip(RoundedCornerShape(5.dp))
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = item.date,
                            fontSize = 12.sp,
                            modifier = Modifier.align(Alignment.End),
                            color = colorResource(id = R.color.text),
                            fontStyle = FontStyle.Italic
                        )
                    }
                }

                Spacer(modifier = Modifier.height(30.dp))
            }


        }

        item {
            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}