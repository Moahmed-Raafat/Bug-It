package com.example.bugit.navigation

import com.example.bugit.common.Constants

sealed class Screens (val route:String)
{
    data object Home:Screens(Constants.HOME)
    data object BugCreation:Screens(Constants.BUG_CREATION)
    data object BugDetails:Screens(Constants.BUG_DETAILS)
    data object BugCreationImageShared:Screens(Constants.BUG_DETAILS)
}