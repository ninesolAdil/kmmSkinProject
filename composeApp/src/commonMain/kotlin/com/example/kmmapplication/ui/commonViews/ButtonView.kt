package com.example.kmmapplication.ui.commonViews

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.requiredHeight
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kmmapplication.ui.theme._627CFF
import com.example.kmmapplication.ui.theme._FFFFFF
import com.example.kmmapplication.ui.theme.mTextStyle
import org.jetbrains.compose.resources.FontResource

@Composable
fun ButtonView(
    onClick: () -> Unit,
    shape: Shape = RoundedCornerShape(15.dp),
    buttonSize: Dp = 45.dp,
    textSize: TextUnit = 12.sp,
    textStyle: TextStyle = MaterialTheme.typography.titleLarge,
    text: String,
    modifier: Modifier,
    contentColor: Color = _FFFFFF,
    containerColor: Color = _627CFF
) {
    Button(
        onClick = onClick,
        modifier = modifier.requiredHeight(buttonSize),
        shape = shape,
        elevation = ButtonDefaults.buttonElevation(3.dp),
        colors = ButtonDefaults.buttonColors(
            contentColor = contentColor,
            containerColor = containerColor

        )
    ) {
        Text(
            text = text,
            fontSize = textSize,
            style = textStyle,
            textAlign = TextAlign.Center
        )
    }
}


@Composable
fun GradientButton(
    onClick: () -> Unit = {},
    textSize: TextUnit = 12.sp,
    shape: Shape = RoundedCornerShape(10.dp),
    fontFamily: FontResource,
    textColor: Color,
    text: String,
    modifier: Modifier

) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent
        ),
        shape = shape,
        contentPadding = PaddingValues()
    ) {
        Box(
            modifier = modifier,
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,

                style = mTextStyle(
                    color = textColor,
                    fontSize = textSize,
                    fontFamily = fontFamily,
                    textAlign = TextAlign.Center,
                )
            )
        }
    }


}


@Composable
fun GradientButtonWithImage(
    modifier: Modifier = Modifier,
    text: String,
    btnSize: Dp = 20.dp,
    spaceWidth: Dp = 8.dp,
    style: TextStyle,
    shape: Shape = RoundedCornerShape(10.dp),
    icon: Painter? = null,
    onClick: () -> Unit = {}
) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent
        ),
        shape = shape,
        contentPadding = PaddingValues()
    ) {
        Row(
            modifier = modifier,
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            icon?.let {
                Image(
                    painter = it,
                    contentDescription = null,
                    modifier = Modifier.size(btnSize)
                )
            }
            if (text.isNotEmpty() && icon != null) {
                Spacer(modifier = Modifier.width(spaceWidth))
            }
            if (text.isNotEmpty()) {
                Text(
                    text = text,
                    style = style,
                )
            }

        }
    }


}




