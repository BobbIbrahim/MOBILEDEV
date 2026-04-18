package com.handylink.handylink.ui.uiMode.noModeUI

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.handylink.handylink.model.account.AccountViewModel
import com.handylink.handylink.model.offline.small.PreferencesViewModel
import com.handylink.handylink.model.offline.small.PreferencesViewModelUserProfile
import com.handylink.handylink.model.profile.ProfileViewModel
import com.handylink.handylink.ui.elements.QuickFixOfflineBar
import com.handylink.handylink.ui.navigation.NavigationActions
import com.handylink.handylink.ui.uiMode.noModeUI.authentication.GoogleInfoScreen
import com.handylink.handylink.ui.uiMode.noModeUI.authentication.LogInScreen
import com.handylink.handylink.ui.uiMode.noModeUI.authentication.RegisterScreen
import com.handylink.handylink.ui.uiMode.noModeUI.authentication.ResetPasswordScreen
import com.handylink.handylink.ui.uiMode.noModeUI.authentication.WelcomeScreen
import com.handylink.handylink.ui.uiMode.noModeUI.navigation.NoModeRoute

@Composable
fun NoModeNavHost(
    rootNavigationActions: NavigationActions,
    accountViewModel: AccountViewModel,
    preferencesViewModel: PreferencesViewModel,
    userViewModel: ProfileViewModel,
    isOffline: Boolean,
    userPreferencesViewModel: PreferencesViewModelUserProfile
) {
  val rootSharedModelNavController = rememberNavController()
  val navigationActions = NavigationActions(rootSharedModelNavController)

  Scaffold(
      topBar = { QuickFixOfflineBar(isVisible = isOffline) },
  ) { innerPadding ->
    NavHost(
        navController = rootSharedModelNavController,
        startDestination = NoModeRoute.WELCOME,
        modifier = Modifier.padding(innerPadding),
        enterTransition = {
          // You can change whatever you want for transitions
          EnterTransition.None
        },
        exitTransition = {
          // You can change whatever you want for transitions
          ExitTransition.None
        }) {
          composable(NoModeRoute.WELCOME) {
            WelcomeScreen(
                navigationActions,
                accountViewModel,
                userViewModel,
                preferencesViewModel,
                rootNavigationActions,
                userPreferencesViewModel)
          }

          composable(NoModeRoute.LOGIN) {
            LogInScreen(
                navigationActions,
                accountViewModel,
                preferencesViewModel,
                rootNavigationActions,
                userPreferencesViewModel,
                userViewModel)
          }
          composable(NoModeRoute.REGISTER) {
            RegisterScreen(
                rootNavigationActions,
                navigationActions,
                accountViewModel,
                userViewModel,
                preferencesViewModel,
                userPreferencesViewModel)
          }
          composable(NoModeRoute.GOOGLE_INFO) {
            GoogleInfoScreen(
                rootNavigationActions,
                accountViewModel,
                userViewModel,
                preferencesViewModel,
                navigationActions,
                userPreferencesViewModel)
          }
          composable(NoModeRoute.RESET_PASSWORD) {
            ResetPasswordScreen(navigationActions, accountViewModel)
          }
        }
  }
}
