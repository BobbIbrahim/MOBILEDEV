package com.handylink.handylink.ui.uiMode.appContentUI.workerMode.quickfix

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.handylink.handylink.model.quickfix.QuickFixViewModel
import com.handylink.handylink.model.switchModes.AppMode
import com.handylink.handylink.ui.navigation.NavigationActions
import com.handylink.handylink.ui.uiMode.appContentUI.userModeUI.quickfix.QuickFixThirdStep
import com.handylink.handylink.ui.uiMode.workerMode.navigation.WorkerScreen

@Composable
fun QuickFixBilling(
    quickFixViewModel: QuickFixViewModel,
    navigationActions: NavigationActions,
    navigationActionsRoot: NavigationActions
) {
  val workerProfile by quickFixViewModel.selectedWorkerProfile.collectAsState()

  QuickFixThirdStep(
      quickFixViewModel = quickFixViewModel,
      workerProfile = workerProfile,
      onQuickFixChange = {
        quickFixViewModel.setUpdateQuickFix(it)
        navigationActions.navigateTo(WorkerScreen.QUIKFIX_ONBOARDING)
      },
      onQuickFixPay = {},
      mode = AppMode.WORKER,
      navigationActionsRoot = navigationActionsRoot)
}
