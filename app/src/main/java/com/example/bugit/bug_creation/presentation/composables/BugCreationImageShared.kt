package com.example.bugit.bug_creation.presentation.composables

import android.net.Uri
import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import com.example.bugit.bug_creation.CloudinaryUploader.initCloudinary
import com.example.bugit.bug_creation.CloudinaryUploader.uploadImageToCloudinary
import com.example.bugit.bug_creation.data.remote.BugModelClass
import com.example.bugit.bug_creation.presentation.viewmodel.BugCreationViewModel
import com.example.bugit.navigation.Screens
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

@ExperimentalMaterial3Api
@Composable
fun BugCreationImageShared(navController: NavController, sharedImageUri: Uri?)
{
    val viewModel: BugCreationViewModel = hiltViewModel()
    val state by viewModel.state.collectAsState()
    val context= LocalContext.current

    var titleState by remember { mutableStateOf("") }
    var descriptionState by remember { mutableStateOf("") }

    var progressBarState by remember { mutableStateOf(false) }
    var buttonState by remember { mutableStateOf(true) }

    var showImageUploader by remember { mutableStateOf(false) }
    var uploadedImageUrl by remember { mutableStateOf<String?>(null) }
    var isUploading by remember { mutableStateOf(false) }

    // Upload shared image when screen starts
    LaunchedEffect(sharedImageUri) {
        sharedImageUri?.let {
            initCloudinary(context)
            uploadImageToCloudinary(context, it) { url ->
                uploadedImageUrl = url
                isUploading = false
                buttonState = true
            }
        }
    }

    LaunchedEffect(state) {
        when {
            state.isLoading -> {
                progressBarState=true
            }
            state.error.isNotEmpty() -> {
                progressBarState=false
                buttonState=true
                Toast.makeText(context,state.error, Toast.LENGTH_SHORT).show()
            }
            state.success -> {
                progressBarState=false
                buttonState=true
                Toast.makeText(context,"Card created successfully", Toast.LENGTH_SHORT).show()
                navController.navigate(Screens.Home.route)

            }
        }
    }

    Column (modifier = Modifier.background(color = colorResource(id = R.color.background))){
        TopAppBar(
            modifier = Modifier.height(60.dp),
            title= {
                Text(
                    text = stringResource(R.string.bug_creation),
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
        Column ()
        {
            Box(modifier = Modifier.fillMaxSize())
            {

                Column (modifier = Modifier
                    .fillMaxSize()
                    .padding(10.dp)){

                    Spacer(modifier = Modifier
                        .fillMaxWidth()
                        .height(20.dp))
                    OutlinedTextField(
                        modifier = Modifier.fillMaxWidth(),
                        value = titleState,
                        label = {
                            Text(
                                text = stringResource(id = R.string.title),
                                fontStyle = FontStyle.Italic,
                                color = colorResource(R.color.text)
                            ) },
                        onValueChange ={titleState=it},
                        colors = OutlinedTextFieldDefaults.colors(
                            unfocusedContainerColor= colorResource(id = R.color.surface_card)
                        )
                    )
                    Spacer(modifier = Modifier
                        .fillMaxWidth()
                        .height(20.dp))
                    OutlinedTextField(
                        modifier = Modifier.fillMaxWidth(),
                        value = descriptionState,
                        label = {
                            Text(
                                text = stringResource(id = R.string.description),
                                fontStyle = FontStyle.Italic,
                                color = colorResource(R.color.text)
                            ) },
                        onValueChange ={descriptionState=it},
                        colors = OutlinedTextFieldDefaults.colors(
                            unfocusedContainerColor= colorResource(id = R.color.surface_card)
                        )
                    )
                    Spacer(modifier = Modifier
                        .fillMaxWidth()
                        .height(20.dp))

                    Card(
                        modifier =
                            Modifier
                                .fillMaxWidth()
                                .height(300.dp)
                                .border(
                                    border = BorderStroke(.5.dp, colorResource(id = R.color.black)),
                                    shape = RoundedCornerShape(5.dp)
                                ),
                        shape = RoundedCornerShape(10.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = colorResource(id = R.color.surface_card)
                        )
                    )
                    {
                        //showing the image
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(300.dp)
                                .padding(10.dp)
                                .clickable {
                                    // Allow re-selecting or replacing the image
                                    showImageUploader = true
                                    buttonState = false
                                },
                            contentAlignment = Alignment.Center
                        ) {

                            if (uploadedImageUrl != null) {
                                AsyncImage(
                                    model = uploadedImageUrl,
                                    contentDescription = "Shared Image",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(10.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                )
                            } else {
                                Box(
                                    modifier = Modifier.fillMaxSize(),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(stringResource(R.string.uploading_image), fontStyle = FontStyle.Italic)
                                }
                            }
                        }


                    }

                    Row (
                        modifier = Modifier
                            .padding(30.dp)
                            .fillMaxSize(),
                        verticalAlignment = Alignment.Bottom,
                        horizontalArrangement = Arrangement.Center)
                    {
                        Button(
                            modifier = Modifier
                                .width(150.dp)
                                .height(50.dp),
                            enabled = buttonState,
                            onClick = {

                                val c = Calendar.getInstance().time
                                val dateFormat = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.ENGLISH)
                                val dateString = dateFormat.format(c)
                                Log.d("Tag","date of the card is: "+dateString)
                                //2025-08-01 14:17:46

                                buttonState = false
                                val bug = BugModelClass(
                                    title = titleState,
                                    description = descriptionState,
                                    documents = listOf(uploadedImageUrl.toString()),
                                    date = dateString/*"2025-07-29 14:17:46"*/
                                )
                                viewModel.bugCreation(bug)
                            },
                            colors = ButtonDefaults.buttonColors(
                                contentColor = colorResource(id = R.color.black),
                                containerColor = colorResource(id = R.color.primary)
                            ),
                            shape = RoundedCornerShape(5.dp),
                        )
                        {
                            Text(text = stringResource(id = R.string.create),
                                fontStyle = FontStyle.Normal,
                                fontSize = 25.sp,
                                color = colorResource(R.color.white)
                            )
                        }
                    }

                }

                if(progressBarState|| isUploading)
                {
                    Row (
                        modifier = Modifier.fillMaxSize(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center)
                    {
                        CircularProgressIndicator()
                    }
                }
            }

        }
    }

}