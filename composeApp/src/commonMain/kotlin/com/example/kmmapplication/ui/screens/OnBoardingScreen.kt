package com.example.kmmapplication.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kmmapplication.ui.commonViews.GradientButton
import com.example.kmmapplication.ui.navigation.childComponent.OnBoardingComponent
import com.example.kmmapplication.ui.navigation.childComponent.SplashComponent
import com.example.kmmapplication.ui.theme._627CFF
import com.example.kmmapplication.ui.theme._6972F0
import com.example.kmmapplication.ui.theme._FFFFFF
import com.example.kmmapplication.ui.theme.sfPro600
import kmmapplication.composeapp.generated.resources.Res
import kmmapplication.composeapp.generated.resources.continues
import org.jetbrains.compose.resources.stringResource

@Composable
fun OnBoardingScreen(component: OnBoardingComponent) {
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