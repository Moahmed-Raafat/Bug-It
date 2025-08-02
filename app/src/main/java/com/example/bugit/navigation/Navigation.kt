package com.example.bugit.navigation

import android.net.Uri
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.bugit.bug_creation.presentation.composables.BugCreation
import com.example.bugit.bug_creation.presentation.composables.BugCreationImageShared
import com.example.bugit.bug_details.BugDetails
import com.example.bugit.home.presentation.composables.Home

@ExperimentalMaterial3Api
@Composable
fun Navigation(sharedImageUri: Uri?)
{
    val navController= rememberNavController()

    LaunchedEffect(sharedImageUri) {
        if (sharedImageUri != null) {
            navController.navigate(Screens.BugCreationImageShared.route)
        }
    }

    NavHost(navController = navController, startDestination = Screens.Home.route)
    {
        composable(route=Screens.Home.route)
        {
            Home(navController = navController)
        }
        composable(route=Screens.BugCreation.route)
        {
            BugCreation(navController = navController)
        }
        composable(
            route = Screens.BugDetails.route + "/{title}/{description}/{imageUrl}/{date}",
            arguments = listOf(
                navArgument("title") { type = NavType.StringType },
                navArgument("description") { type = NavType.StringType },
                navArgument("imageUrl") {
                    type = NavType.StringType
                    defaultValue = "" // or ""
                    nullable = true
                },
                navArgument("date") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val title = backStackEntry.arguments?.getString("title") ?: ""
            val description = backStackEntry.arguments?.getString("description") ?: ""
            val imageUrl = backStackEntry.arguments?.getString("imageUrl") ?: ""
            val date = backStackEntry.arguments?.getString("date") ?: ""

            BugDetails(title, description, imageUrl, date)
        }
        composable(route=Screens.BugCreationImageShared.route)
        {
            BugCreationImageShared(navController = navController,sharedImageUri)
        }

    }

}