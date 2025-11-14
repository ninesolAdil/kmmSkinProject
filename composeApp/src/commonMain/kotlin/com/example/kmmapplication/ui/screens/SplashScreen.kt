package com.example.kmmapplication.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kmmapplication.domain.appModels.AppScreenConfig
import com.example.kmmapplication.ui.commonViews.GradientButton
import com.example.kmmapplication.ui.commonViews.LottieAnimation
import com.example.kmmapplication.ui.navigation.RootComponent
import com.example.kmmapplication.ui.navigation.childComponent.SplashComponent
import com.example.kmmapplication.ui.theme._627CFF
import com.example.kmmapplication.ui.theme._6972F0
import com.example.kmmapplication.ui.theme._FFFFFF
import com.example.kmmapplication.ui.theme.sfPro600
import kmmapplication.composeapp.generated.resources.Res
import kmmapplication.composeapp.generated.resources.continues
import kotlinx.coroutines.delay
import org.jetbrains.compose.resources.stringResource


@Composable
fun SplashScreen(component: SplashComponent) {

    var showSplashButton by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        delay(4800L)
        showSplashButton = true
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.9f),
            verticalArrangement = Arrangement.SpaceEvenly,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
                LottieAnimation(
                iterations = 1,
                    lottieRes = "files/raw/skin.json",
                modifier = Modifier
                    .weight(0.2f)
                    .fillMaxWidth()
                    .wrapContentHeight()
            )

        }

        AnimatedContent(
            modifier = Modifier
                .wrapContentSize()
                .padding(12.dp),
            targetState = showSplashButton,
            transitionSpec = {
                slideInVertically(tween(300)) { h -> h } togetherWith
                        slideOutVertically(tween(300)) { h -> -h }
            },

            ) {
            if (it) {
                Box(modifier = Modifier.fillMaxWidth()) {

                        GradientButton(
                            textSize = 15.sp,
                            fontFamily = sfPro600,
                            text = stringResource(Res.string.continues),
                            textColor = _FFFFFF,
                            modifier = Modifier
                                .padding(12.dp)
                                .fillMaxWidth()
                                .background(
                                    brush = Brush.linearGradient(
                                        colors =  listOf(
                                            _627CFF,
                                            _6972F0
                                        ) ,
                                        start = Offset(0f, 0f),
                                        end = Offset(1000f, 0f)

                                    ),
                                    shape = RoundedCornerShape(14.dp)
                                )
                                .padding(horizontal = 16.dp, vertical = 14.dp),
                            onClick = {
                                component. navigateNext()

                            }
                        )


                }
            }

        }


    }


}
