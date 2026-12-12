package com.kaer.starsu.ui.component

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.paint
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kaer.starsu.R
import kotlin.math.sin
import kotlin.random.Random
import kotlinx.coroutines.delay

/**
 * StarSU star-trail night theme: deep-blue glass over the user's
 * star-trail photo, violet -> pink accents. Token names kept stable.
 */
object EasySuGlass {
    val Cream = Color(0xFF061233)
    val Lavender = Color(0xFF0A1E52)
    val CardWhite = Color(0x2E16306E)
    val Ink = Color(0xFFFFFFFF)
    val Muted = Color(0xFFB9C8F2)
    val Violet = Color(0xFF8B5CF6)
    val Pink = Color(0xFFEC7FB8)
    val SoftBorder = Color(0x4D8CAAFF)

    val gradient: Brush
        get() = Brush.linearGradient(listOf(Violet, Pink))

    val backgroundBrush: Brush
        get() = Brush.verticalGradient(listOf(Cream, Lavender))

    val borderBrush: Brush
        get() = Brush.linearGradient(
            listOf(Violet.copy(alpha = 0.7f), Pink.copy(alpha = 0.55f))
        )

    val cardShape = RoundedCornerShape(28.dp)
    val capsuleShape = RoundedCornerShape(999.dp)
}

/**
 * Per-page photos: five pictures shuffled once per app launch and dealt to
 * the five main pages (home / superuser / module / terminal / settings)
 * without repeats. MainScreen remembers the shuffle and provides each
 * page's drawable through [LocalEasySuPageBackground].
 */
/** 鸡坤nb: fixed background per page, in order. Terminal/music reuse home/module. */
val EasySuPageBackgrounds = listOf(
    R.drawable.jikunnb_bg_home, // 0 home: blue trollface (animated)
    R.drawable.jikunnb_bg_super, // 1 superuser: black-white cathedral
    R.drawable.jikunnb_bg_module, // 2 module: LOVE purple eyes
    R.drawable.jikunnb_bg_terminal, // 3 terminal: window meteors
    R.drawable.jikunnb_bg_music, // 4 music: deep-blue star trails
    R.drawable.jikunnb_bg_settings, // 5 settings: tree
)

val LocalEasySuPageBackground = staticCompositionLocalOf { R.drawable.easysu_banner }

/** Full-page photo background with a dark scrim so text stays readable. */
@Composable
fun EasySuPageBackground(modifier: Modifier = Modifier) {
    Box(modifier.fillMaxSize()) {
        Image(
            painter = painterResource(LocalEasySuPageBackground.current),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize(),
        )
        Box(
            Modifier.fillMaxSize().background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFF04102E).copy(alpha = 0.38f),
                        Color(0xFF04102E).copy(alpha = 0.28f),
                        Color(0xFF04102E).copy(alpha = 0.55f),
                    )
                )
            )
        )
    }
}

/** Staggered fade + rise entrance. */
@Composable
fun Modifier.easySuEntrance(index: Int = 0): Modifier {
    val progress = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        delay((index * 70).toLong())
        progress.animateTo(1f, tween(520, easing = FastOutSlowInEasing))
    }
    return this.graphicsLayer {
        alpha = progress.value
        translationY = (1f - progress.value) * 36f
        scaleX = 0.97f + 0.03f * progress.value
        scaleY = 0.97f + 0.03f * progress.value
    }
}

/** Violet -> pink gradient border, used around the dark terminal panel. */
fun Modifier.easySuGradientBorder(shape: RoundedCornerShape): Modifier =
    this.border(1.4.dp, EasySuGlass.borderBrush, shape)

/**
 * Seaside anime photo card background: user's seaside picture (different
 * crops per card) under a dark gradient scrim, hairline bright border and
 * soft shadow. Apply to a transparent Surface/AppCard.
 */
@Composable
fun Modifier.easySuSeaCard(
    resId: Int,
    shape: RoundedCornerShape,
    scrimTop: Float = 0.10f,
    scrimBottom: Float = 0.42f,
    photoAlpha: Float = 1f,
): Modifier =
    this
        .shadow(
            16.dp, shape, clip = false,
            ambientColor = Color(0xFF0B3B6E).copy(alpha = 0.45f),
            spotColor = EasySuGlass.Violet.copy(alpha = 0.30f),
        )
        .clip(shape)
        .paint(painterResource(resId), contentScale = ContentScale.Crop, alpha = photoAlpha)
        .background(
            Brush.verticalGradient(
                listOf(
                    Color(0xFF04102E).copy(alpha = scrimTop),
                    Color(0xFF04102E).copy(alpha = scrimBottom),
                )
            )
        )
        .border(1.dp, Color.White.copy(alpha = 0.35f), shape)

/** Deep-blue translucent glass card with hairline starlight border. */
@Composable
fun EasySuGlassCard(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 28.dp,
    contentPadding: Dp = 18.dp,
    content: @Composable () -> Unit,
) {
    val shape = RoundedCornerShape(cornerRadius)
    Box(
        modifier = modifier
            .shadow(
                14.dp, shape, clip = false,
                ambientColor = Color(0xFF1D4ED8).copy(alpha = 0.35f),
                spotColor = EasySuGlass.Violet.copy(alpha = 0.30f),
            )
            .clip(shape)
            .background(EasySuGlass.CardWhite)
            .border(1.dp, EasySuGlass.SoftBorder, shape)
            .padding(contentPadding)
    ) { content() }
}

/**
 * Home background: clean big-troll photo, small trolls continuously falling
 * from the sky behind the big troll (transparent big-troll overlay on top,
 * so falling trolls never stick to its face). One infinite transition;
 * the phase is only read inside the Canvas draw scope, so frames redraw
 * without recomposing the page.
 */
@Composable
fun EasySuAnimatedBackground(modifier: Modifier = Modifier) {
    val transition = rememberInfiniteTransition(label = "jikunnb-home")
    val phase by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(12_000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "trolls-fall",
    )
    // x lane, start offset, fall speed (cycles per phase), size, sway phase, tilt
    val trolls = remember {
        val rnd = Random(11)
        List(22) {
            floatArrayOf(
                rnd.nextFloat(),
                rnd.nextFloat(),
                1.6f + rnd.nextFloat() * 1.8f,
                0.045f + rnd.nextFloat() * 0.075f,
                rnd.nextFloat() * 6.28f,
                (rnd.nextFloat() - 0.5f) * 36f,
            )
        }
    }
    val trollBitmap = ImageBitmap.imageResource(R.drawable.jikunnb_troll_small)
    Box(modifier.clip(RoundedCornerShape(0.dp))) {
        Image(
            painter = painterResource(LocalEasySuPageBackground.current),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.matchParentSize(),
        )
        Canvas(Modifier.matchParentSize()) {
            val t = phase
            trolls.forEach { tr ->
                val progress = (tr[1] + t * tr[2]) % 1.15f
                val y = (progress - 0.08f) * size.height
                val sway = sin(t * 6.28f * 2f + tr[4]) * size.width * 0.012f
                val cx = tr[0] * size.width + sway
                val w = tr[3] * size.width
                val h = w * 0.835f
                val alpha = when {
                    progress < 0.04f -> progress / 0.04f
                    progress > 1.05f -> (1.15f - progress) / 0.10f
                    else -> 1f
                }.coerceIn(0f, 1f) * 0.95f
                withTransform({
                    rotate(tr[5] + sin(t * 6.28f + tr[4]) * 10f, Offset(cx, y))
                }) {
                    drawImage(
                        image = trollBitmap,
                        dstOffset = IntOffset((cx - w / 2f).toInt(), (y - h / 2f).toInt()),
                        dstSize = IntSize(w.toInt().coerceAtLeast(1), h.toInt().coerceAtLeast(1)),
                        alpha = alpha,
                    )
                }
            }
        }
        // Big troll again on top (transparent elsewhere): falling trolls
        // pass behind its face instead of sticking to it.
        Image(
            painter = painterResource(R.drawable.jikunnb_troll_big_overlay),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.matchParentSize(),
        )
        Box(
            Modifier.matchParentSize().background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFF04102E).copy(alpha = 0.06f),
                        Color(0xFF04102E).copy(alpha = 0.16f),
                    )
                )
            )
        )
    }
}

/** Home hero: animated star-trail photo with white title. */
@Composable
fun EasySuHero(modifier: Modifier = Modifier) {
    val shape = RoundedCornerShape(32.dp)
    Box(
        modifier = modifier
            .easySuEntrance(0)
            .shadow(
                18.dp, shape, clip = false,
                ambientColor = Color(0xFF1D4ED8).copy(alpha = 0.45f),
                spotColor = EasySuGlass.Violet.copy(alpha = 0.35f),
            )
            .clip(shape)
            .border(1.dp, Color.White.copy(alpha = 0.28f), shape)
    ) {
        EasySuAnimatedBackground(Modifier.matchParentSize())
        Box(
            Modifier.matchParentSize().background(
                Brush.horizontalGradient(
                    listOf(
                        Color(0xFF04102E).copy(alpha = 0.55f),
                        Color.Transparent,
                    )
                )
            )
        )
        Column(Modifier.padding(horizontal = 22.dp, vertical = 20.dp)) {
            Text(
                text = "鸡坤nb",
                color = Color.White,
                fontSize = 34.sp,
                fontWeight = FontWeight.Black,
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = "by kaer",
                color = EasySuGlass.Muted,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
            )
            Spacer(Modifier.height(12.dp))
            Box(
                Modifier
                    .clip(EasySuGlass.capsuleShape)
                    .background(EasySuGlass.gradient)
                    .padding(horizontal = 14.dp, vertical = 6.dp)
            ) {
                Text(
                    text = "鸡坤nb",
                    color = Color.White,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                )
            }
        }
    }
}
