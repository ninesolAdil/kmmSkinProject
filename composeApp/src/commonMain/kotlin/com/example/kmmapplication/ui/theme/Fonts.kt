package com.example.kmmapplication.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit
import kmmapplication.composeapp.generated.resources.Res
import kmmapplication.composeapp.generated.resources.sf_text_pro_400
import kmmapplication.composeapp.generated.resources.sf_text_pro_500
import kmmapplication.composeapp.generated.resources.sf_text_pro_600
import kmmapplication.composeapp.generated.resources.sf_text_pro_700
import org.jetbrains.compose.resources.Font
import org.jetbrains.compose.resources.FontResource


val sfPro700 = Res.font.sf_text_pro_700
 val sfPro600 = Res.font.sf_text_pro_600
val sfPro500 = Res.font.sf_text_pro_500
val sfPro400 = Res.font.sf_text_pro_400


@Composable
fun mTextStyle(
    color: Color = lightBlack,
    fontFamily: FontResource,
    fontSize: TextUnit,
    textAlign: TextAlign = TextAlign.Start,
    lineHeight: TextUnit? = null
): TextStyle {
    return TextStyle(
        color = color,
        fontFamily = FontFamily(Font(fontFamily)),
        fontSize = fontSize,
        textAlign = textAlign,
        lineHeight = lineHeight ?: TextUnit.Unspecified
    )
}
