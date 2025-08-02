package com.example.bugit.bug_details

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.bugit.R

@ExperimentalMaterial3Api
@Composable
fun BugDetails(title: String, description: String, imageUrl: String, date: String)
{

    Column (
        modifier = Modifier.fillMaxSize().background(color = colorResource( R.color.background)))
    {
        TopAppBar(
            modifier = Modifier.height(60.dp),
            title= {

                Text(
                    text= stringResource(R.string.bug_details),
                    fontWeight = FontWeight.Bold,
                    color = colorResource(R.color.white),
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center)

                   },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = colorResource(R.color.primary),
                titleContentColor = colorResource(R.color.white)
            )
        )

        Column (modifier = Modifier.fillMaxSize().padding(15.dp)){
            Spacer(modifier = Modifier
                .fillMaxWidth()
                .height(30.dp))
            Row (
                modifier = Modifier.fillMaxWidth().padding(5.dp),
                horizontalArrangement = Arrangement.End)
            {
                Text(text=date, color = colorResource(R.color.text))
            }

            Row (
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center)
            {
                AsyncImage(
                    model = imageUrl,
                    contentDescription = description,
                    contentScale = ContentScale.Crop,
                    placeholder = painterResource(R.drawable.image_icon),
                    error = painterResource(R.drawable.error),
                    modifier = Modifier.width(400.dp).height(400.dp).clip(RoundedCornerShape(5.dp))
                )
            }
            Spacer(modifier = Modifier
                .fillMaxWidth()
                .height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth().padding(5.dp,0.dp),
                horizontalArrangement = Arrangement.Start)
            {
                Text(text=title, fontSize = 25.sp, color = colorResource(R.color.text))
            }
            Spacer(modifier = Modifier
                .fillMaxWidth()
                .height(5.dp))
            Row(
                modifier = Modifier.fillMaxWidth().padding(20.dp,0.dp),
                horizontalArrangement = Arrangement.Start)
            {
                Text(text=description, fontSize = 15.sp, color = colorResource(R.color.text))
            }
        }


    }
}