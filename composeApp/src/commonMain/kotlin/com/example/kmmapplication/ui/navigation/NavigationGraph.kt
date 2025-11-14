package com.example.kmmapplication.ui.navigation

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredHeight
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.arkivanov.decompose.extensions.compose.stack.Children
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import com.arkivanov.decompose.router.stack.ChildStack
import com.example.kmmapplication.domain.appModels.AppScreenConfig
import com.example.kmmapplication.ui.screens.DashboardScreen
import com.example.kmmapplication.ui.screens.MoreFeatureScreen
import com.example.kmmapplication.ui.screens.OnBoardingScreen
import com.example.kmmapplication.ui.screens.ProductScreen
import com.example.kmmapplication.ui.screens.ReportScreen
import com.example.kmmapplication.ui.screens.SplashScreen
import com.example.kmmapplication.ui.theme._627CFF
import com.example.kmmapplication.ui.theme._B7B3B3
import com.example.kmmapplication.ui.theme.mTextStyle
import com.example.kmmapplication.ui.theme.sfPro400
import kmmapplication.composeapp.generated.resources.Res
import kmmapplication.composeapp.generated.resources.ic_app_bg

import org.jetbrains.compose.resources.painterResource


// ---------- 4) NavigationGraph composable (root UI, replaced NavController with RootComponent) ----------
@Composable
fun NavigationGraph(
    rootComponent: RootComponent,
    /*   isConsentClicked: State<Boolean>,
       mAppDataStore: AppDataStore = koinInject(),
       mQuestionViewModel: OnBoardingQuestionViewModel = koinViewModel(),
       mNetworkVieModel: NetworkViewModel = koinViewModel(),
       remoteViewModel: RemoteViewModel = koinViewModel(),*/
) {
    /*  val isPurchased by mAppDataStore.isPurchased.collectAsState(initial = false)
      val isConnected by mNetworkVieModel.isConnected.collectAsState()
      val remoteConfig by remoteViewModel.remoteConfig.collectAsState(initial = RemoteAdSettings())

      val onBoardingState = mQuestionViewModel.state.collectAsState().value
      val showExitDialog = remember { mutableStateOf(false) }
      val isSmallBannerFailToLoad = remember { mutableStateOf(false) }
      val context = LocalContext.current
  */
    // Create Decompose ComponentContext and RootComponent (remember across recompositions)


    // derive which bottom bar should be shown from current active child
    val childStack by rootComponent.childStack.subscribeAsState()
    val bottomNavScreens: List<AppScreenConfig> = listOf(
        AppScreenConfig.DashBoard,
        AppScreenConfig.Product(),
        AppScreenConfig.Report,
        AppScreenConfig.MoreFeature,
        AppScreenConfig.Setting
    )

    val showBottomBar = childStack.active.configuration in bottomNavScreens
    /*
      // side effect used earlier to restrict starting screen - keep behaviour
       LaunchedEffect(activeInstance) {
           val shouldRestrict = activeInstance in listOf(
               AppScreenConfig.Splash,
               AppScreenConfig.OnBoarding
               // map other onboarding/initial screens here if needed
           )
           isStartingScreen = shouldRestrict
       }

       GetStatusOfSubscription(mAppDataStore = mAppDataStore)
   */
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color.Unspecified,
        bottomBar = {
            /*if (showBottomBar && isConnected && !isPurchased && remoteConfig.homeBannerAd.value) {
                LoadAndShowBannerAd(
                    onAdLoad = { isSmallBannerFailToLoad.value = false },
                    onAdFailToLoad = { isSmallBannerFailToLoad.value = true },
                    modifier = Modifier
                        .padding(bottom = 50.dp)
                        .background(Color.White)
                )
            }*/
        }
    ) { innerPadding ->
        Box(modifier = Modifier.fillMaxSize()) {
            // background image (same as before)
            Image(
                painter = painterResource(Res.drawable.ic_app_bg),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.FillBounds
            )



              AppNavHost(
                  childStack = childStack,
                  modifier = Modifier
                      .padding(innerPadding)
                      .fillMaxWidth()
              )

            // bottom bar
            if (showBottomBar) {

                BottomBarNav(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .padding(bottom = 10.dp)
                        .background(Color.Transparent),
                    childStack = childStack,
                    component = rootComponent
                )
            }
        }

        /*   // back handling: custom logic + let Decompose do pop handling
           com.arkivanov.essenty.backhandler.BackHandler {
               when (activeInstance) {
                   is AppScreenConfig.DashBoard -> showExitDialog.value = !showExitDialog.value
                   is AppScreenConfig.Product,
                   is AppScreenConfig.NativeFullScreenAd,
                   is AppScreenConfig.Report -> rootComponent.navigateTo(AppScreenConfig.DashBoard)

                   is AppScreenConfig.Premium -> {
                       rootComponent.pop()
                       isInterstitialShown = false
                   }

                   is AppScreenConfig.Splash, is AppScreenConfig.OnBoarding -> {
                       // disabled back press for these screens
                   }

                   else -> rootComponent.pop()
               }
           }*/
    }

    // persist last viewed screen (similar to your previous LaunchedEffect)
    /* LaunchedEffect(activeInstance) {
         val routeName = when (activeInstance) {
             is AppScreenConfig.Splash -> "Splash_screen"
             is AppScreenConfig.DashBoard -> "Home"
             is AppScreenConfig.Product -> "Product"
             is AppScreenConfig.Report -> "Report"
             is AppScreenConfig.MoreFeature -> "More"
             else -> null
         }
         routeName?.let { mAppDataStore.saveLastViewedScreen(it) }
     }*/

    // permission handler etc.
//    HandlePendingPermissions()

    /*if (showExitDialog.value) {
        ExitDialog(
            exitNow = {
                context.findActivity()?.apply {
                    finishAffinity()
                    finish()
                }
                kotlin.system.exitProcess(0)
            },
            cancel = { showExitDialog.value = false },
            onDismissRequest = { showExitDialog.value = false }
        )
    }*/
}

// ---------- 5) AppNavHost now uses Decompose Children ----------
@Composable
private fun AppNavHost(
//    isConsentClicked: State<Boolean>,
    modifier: Modifier = Modifier,
    childStack: ChildStack<AppScreenConfig, RootComponent.Child>
) {
    Children(
        stack = childStack,
        modifier = Modifier,
    ) { child ->
        when (val instance = child.instance) {
            is RootComponent.Child.SplashScreen -> SplashScreen(instance.component)
            is RootComponent.Child.OnBoarding -> OnBoardingScreen(instance.component)
            is RootComponent.Child.Dashboard -> DashboardScreen(instance.component)
            is RootComponent.Child.Product -> ProductScreen(instance.component)
            is RootComponent.Child.Report -> ReportScreen(instance.component)
            is RootComponent.Child.MoreFeature -> MoreFeatureScreen(instance.component)
            else -> {}
        }
    }
}

// ---------- 6) BottomBarNav & AddItem adapted to RootComponent ----------
@Composable
fun BottomBarNav(modifier: Modifier = Modifier, component: RootComponent,  childStack: ChildStack<AppScreenConfig, RootComponent.Child>) {
    val bottomNavScreens: List<AppScreenConfig> = listOf(
        AppScreenConfig.DashBoard,
        AppScreenConfig.Product(),
        AppScreenConfig.Report,
        AppScreenConfig.MoreFeature
    )

    val activeInstance = childStack.active.configuration

    Box(modifier = modifier) {
        Box(
            modifier = Modifier
                .padding(top = 15.dp, start = 20.dp, end = 20.dp)
                .shadow(elevation = 1.dp, shape = RoundedCornerShape(30.dp))
                .background(color = Color.White, shape = RoundedCornerShape(30.dp))
                .fillMaxWidth()
                .requiredHeight(65.dp)
        )

        Row(
            modifier = Modifier
                .padding(bottom = 50.dp, start = 20.dp, end = 20.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            bottomNavScreens.forEach { screen ->
                val isSelected = activeInstance::class == screen::class
                AddItem(screen = screen, isSelected = isSelected) { screenRoute ->
                    val route = when (screenRoute) {
                        "Home" -> AppScreenConfig.DashBoard
                        "Product" -> AppScreenConfig.Product()
                        "Report" -> AppScreenConfig.Report
                        "MoreFeature" -> AppScreenConfig.MoreFeature
                        else -> AppScreenConfig.DashBoard
                    }

                    component.navigateTo(route)
                }
            }
        }
    }
}


@Composable
fun AddItem(
    screen: AppScreenConfig,
    isSelected: Boolean,
    onClick: (String?) -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clickable(
                interactionSource = interactionSource,
                indication = null
            ) {
                if (!isSelected) {
                    onClick(screen.route)
                }
            }
            .padding(vertical = 3.dp)
    ) {
        Box(
            modifier = Modifier
                .then(
                    if (isSelected) Modifier.size(50.dp) else Modifier
                        .width(50.dp)
                        .wrapContentHeight()
                        .padding(top = 18.dp)
                )
                .background(
                    color = if (isSelected) _627CFF else Color.Transparent,
                    shape = CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            if (isSelected) screen.iconFocused else screen.icon?.let {
                Icon(
                    painter = painterResource(
                        resource = it
                    ),
                    contentDescription = "icon",
                    tint = if (isSelected) Color.White else Color.Gray,
                    modifier = Modifier.wrapContentSize()
                )
            }
        }

        Spacer(modifier = Modifier.height(if (isSelected) 1.dp else 3.dp))


        Text(
            text = when (screen) {
                is AppScreenConfig.DashBoard -> "Home"
                is AppScreenConfig.Product -> "Product"
                is AppScreenConfig.Report -> "Report"
                is AppScreenConfig.MoreFeature -> "More"
                else -> ""
            },
            style = mTextStyle(
                fontSize = 12.sp,
                color = if (isSelected) _627CFF else _B7B3B3,
                fontFamily = sfPro400,
                textAlign = TextAlign.Center
            )
        )
    }
}