package com.example.bugit.main_activity

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.example.bugit.navigation.Navigation
import com.example.bugit.ui.theme.BugItTheme
import dagger.hilt.android.AndroidEntryPoint

@ExperimentalMaterial3Api
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)

        installSplashScreen()

        val imageUri: Uri? = if (intent?.action == Intent.ACTION_SEND && intent.type?.startsWith("image/") == true)
        {
            intent.getParcelableExtra(Intent.EXTRA_STREAM) as? Uri
        }
        else
        {
            null
        }
        Log.d("TAG","image received from the intent: "+imageUri)


        enableEdgeToEdge()
        setContent {
            BugItTheme {
                Navigation(sharedImageUri = imageUri)
            }
        }
    }
}

