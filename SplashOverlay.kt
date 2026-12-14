package com.amoreproject.nihongozero.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.amoreproject.nihongozero.R
import com.amoreproject.nihongozero.ui.theme.CardWhite
import com.amoreproject.nihongozero.ui.theme.HankoRed
import com.amoreproject.nihongozero.ui.theme.SandSurface
import com.amoreproject.nihongozero.ui.theme.SumiInk
import com.amoreproject.nihongozero.ui.theme.WarmGray
import com.amoreproject.nihongozero.ui.theme.WashiBg
import com.amoreproject.nihongozero.ui.theme.WashiBorderStrong
import com.amoreproject.nihongozero.ui.theme.WashiSep

@Composable
fun SplashOverlay(visible: Boolean) {
    var started by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { started = true }

    val logoScale by animateFloatAsState(
        targetValue = if (started) 1f else 0.86f,
        animationSpec = tween(durationMillis = 600, easing = FastOutSlowInEasing),
        label = "splashScale"
    )

    AnimatedVisibility(
        visible = visible,
        exit = fadeOut(animationSpec = tween(550))
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(WashiBg),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    modifier = Modifier
                        .size(84.dp)
                        .scale(logoScale)
                        .shadow(10.dp, RoundedCornerShape(22.dp), ambientColor = SumiInk.copy(alpha = 0.08f))
                        .clip(RoundedCornerShape(22.dp))
                        .background(CardWhite)
                        .border(1.dp, WashiBorderStrong, RoundedCornerShape(22.dp))
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.nihongozero_icon),
                        contentDescription = "Amore Project",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                Spacer(modifier = Modifier.height(18.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "Amore",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Black,
                        color = SumiInk,
                        letterSpacing = (-0.5).sp
                    )
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(999.dp))
                            .background(SandSurface)
                            .border(1.dp, WashiSep, RoundedCornerShape(999.dp))
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = "PROJECT",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = HankoRed,
                            letterSpacing = 1.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "日本語の学び • JLPT N5–N4",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = WarmGray,
                    letterSpacing = 1.5.sp
                )
            }
        }
    }
}
