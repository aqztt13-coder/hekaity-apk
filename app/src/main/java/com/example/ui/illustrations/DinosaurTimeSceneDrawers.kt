package com.example.ui.illustrations

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import com.example.data.MascotType
import com.example.data.SceneType
import com.example.ui.theme.CoralPink
import com.example.ui.theme.DeepNavy
import com.example.ui.theme.DeepPurple
import com.example.ui.theme.FreshGreen
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.StarGold
import com.example.ui.theme.SunnyYellow
import com.example.ui.theme.WarmOrange

internal fun DrawScope.drawDinosaurOrTimeScene(
    sceneType: SceneType,
    mascot: MascotType
) {
    when (sceneType) {
        SceneType.DINO_GREEN_VALLEY -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF93E2FF), Color(0xFFE7FCEB))))
            drawCircle(SunnyYellow, size.minDimension * 0.12f, Offset(size.width * 0.82f, size.height * 0.2f))
            // Distant calm volcano hill
            val volcano = Path().apply {
                moveTo(size.width * 0.08f, size.height * 0.74f)
                lineTo(size.width * 0.24f, size.height * 0.36f)
                lineTo(size.width * 0.34f, size.height * 0.36f)
                lineTo(size.width * 0.48f, size.height * 0.74f)
                close()
            }
            drawPath(volcano, color = Color(0xFF8C6B5D))
            drawRect(FreshGreen, Offset(0f, size.height * 0.7f), Size(size.width, size.height * 0.3f))
            // Friendly cute green long-neck dino
            drawOval(Color(0xFF399E68), Offset(size.width * 0.22f, size.height * 0.56f), Size(size.width * 0.24f, size.height * 0.2f))
            drawLine(Color(0xFF399E68), Offset(size.width * 0.38f, size.height * 0.62f), Offset(size.width * 0.44f, size.height * 0.4f), 22f, StrokeCap.Round)
            drawCircle(Color(0xFF399E68), size.minDimension * 0.07f, Offset(size.width * 0.46f, size.height * 0.38f))
            drawMascotFace(mascot, Offset(size.width * 0.74f, size.height * 0.62f), size.minDimension * 0.15f)
        }

        SceneType.DINO_COLORFUL_EGGS -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFFA2E8FF), Color(0xFFFFF7DF))))
            drawRect(Color(0xFF66C78A), Offset(0f, size.height * 0.72f), Size(size.width, size.height * 0.28f))
            // Warm cozy nest
            drawOval(Color(0xFFA87446), Offset(size.width * 0.14f, size.height * 0.64f), Size(size.width * 0.44f, size.height * 0.18f))
            // Colorful spotted dino eggs
            listOf(0.22f to CoralPink, 0.33f to SunnyYellow, 0.44f to SkyBlue).forEach { (xf, col) ->
                drawOval(col, Offset(size.width * xf, size.height * 0.48f), Size(size.minDimension * 0.13f, size.minDimension * 0.19f))
                drawCircle(PureWhite.copy(alpha = 0.8f), 7f, Offset(size.width * xf + 16f, size.height * 0.56f))
            }
            drawMascotFace(mascot, Offset(size.width * 0.74f, size.height * 0.62f), size.minDimension * 0.15f)
        }

        SceneType.DINO_TRICERATOPS_FRIEND -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF83D9FF), Color(0xFFE6FAED))))
            drawRect(FreshGreen, Offset(0f, size.height * 0.68f), Size(size.width, size.height * 0.32f))
            // Cute orange triceratops silhouette
            drawOval(WarmOrange, Offset(size.width * 0.16f, size.height * 0.52f), Size(size.width * 0.34f, size.height * 0.24f))
            drawCircle(Color(0xFFF7B45C), size.minDimension * 0.13f, Offset(size.width * 0.44f, size.height * 0.56f))
            drawCircle(PureWhite, 8f, Offset(size.width * 0.48f, size.height * 0.53f))
            drawMascotFace(mascot, Offset(size.width * 0.74f, size.height * 0.62f), size.minDimension * 0.15f)
        }

        SceneType.DINO_RACING_TRACK -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFFFFD885), Color(0xFFFFF5DC))))
            drawRect(Color(0xFFE8A45C), Offset(0f, size.height * 0.68f), Size(size.width, size.height * 0.32f))
            // Finish banner
            drawLine(Color(0xFF7D4E2D), Offset(size.width * 0.78f, size.height * 0.32f), Offset(size.width * 0.78f, size.height * 0.78f), 10f)
            drawRoundRect(CoralPink, Offset(size.width * 0.46f, size.height * 0.34f), Size(size.width * 0.32f, size.height * 0.09f), CornerRadius(12f, 12f))
            drawOval(FreshGreen, Offset(size.width * 0.16f, size.height * 0.54f), Size(size.width * 0.26f, size.height * 0.18f))
            drawMascotFace(mascot, Offset(size.width * 0.54f, size.height * 0.62f), size.minDimension * 0.15f)
        }

        SceneType.TIME_GRANDPA_CLOCK -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF3E2D73), Color(0xFF6B53A8))))
            drawSceneSparkleStars(14, StarGold)
            // Golden grandfather clock
            drawRoundRect(Color(0xFF8C5A34), Offset(size.width * 0.2f, size.height * 0.2f), Size(size.width * 0.26f, size.height * 0.68f), CornerRadius(24f, 24f))
            val dialCenter = Offset(size.width * 0.33f, size.height * 0.36f)
            drawCircle(SunnyYellow, size.minDimension * 0.12f, dialCenter)
            drawCircle(Color(0xFFFFF8E1), size.minDimension * 0.095f, dialCenter)
            drawLine(DeepNavy, dialCenter, Offset(dialCenter.x, dialCenter.y - 24f), 5f, StrokeCap.Round)
            drawLine(CoralPink, dialCenter, Offset(dialCenter.x + 20f, dialCenter.y + 8f), 5f, StrokeCap.Round)
            drawMascotFace(mascot, Offset(size.width * 0.68f, size.height * 0.6f), size.minDimension * 0.16f)
        }

        SceneType.TIME_BABYLON_GARDENS -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF6EC3FF), Color(0xFFFFF4D6))))
            drawCircle(SunnyYellow, size.minDimension * 0.12f, Offset(size.width * 0.84f, size.height * 0.2f))
            // Hanging garden terraces
            drawRoundRect(Color(0xFFE6C08A), Offset(size.width * 0.14f, size.height * 0.54f), Size(size.width * 0.72f, size.height * 0.4f), CornerRadius(18f, 18f))
            drawRoundRect(Color(0xFFD6A86E), Offset(size.width * 0.24f, size.height * 0.36f), Size(size.width * 0.52f, size.height * 0.22f), CornerRadius(16f, 16f))
            // Blue Babylon arch & waterfall strip
            drawArc(SkyBlue, 180f, 180f, true, Offset(size.width * 0.28f, size.height * 0.64f), Size(size.width * 0.22f, size.height * 0.44f))
            listOf(0.28f, 0.44f, 0.68f).forEach { xf ->
                drawCircle(FreshGreen, size.minDimension * 0.06f, Offset(size.width * xf, size.height * 0.36f))
            }
            drawMascotFace(mascot, Offset(size.width * 0.64f, size.height * 0.64f), size.minDimension * 0.15f)
        }

        SceneType.TIME_DESERT_CARAVAN -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFFFFC76B), Color(0xFFFFF0C7))))
            drawCircle(SunnyYellow, size.minDimension * 0.14f, Offset(size.width * 0.2f, size.height * 0.24f))
            drawRect(WarmOrange, Offset(0f, size.height * 0.7f), Size(size.width, size.height * 0.3f))
            // Warm silk caravan tent & palm oasis
            val tent = Path().apply {
                moveTo(size.width * 0.14f, size.height * 0.74f)
                lineTo(size.width * 0.3f, size.height * 0.46f)
                lineTo(size.width * 0.46f, size.height * 0.74f)
                close()
            }
            drawPath(tent, color = DeepPurple)
            drawRoundRect(Color(0xFF7D4E2D), Offset(size.width * 0.8f, size.height * 0.42f), Size(14f, size.height * 0.34f), CornerRadius(6f, 6f))
            drawCircle(FreshGreen, size.minDimension * 0.12f, Offset(size.width * 0.82f, size.height * 0.4f))
            drawMascotFace(mascot, Offset(size.width * 0.62f, size.height * 0.64f), size.minDimension * 0.15f)
        }

        SceneType.TIME_ANCIENT_CITADEL -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF75BFFF), Color(0xFFE9F7FF))))
            drawRect(FreshGreen, Offset(0f, size.height * 0.74f), Size(size.width, size.height * 0.26f))
            // Sandstone fortress towers
            drawRoundRect(Color(0xFFE5C48F), Offset(size.width * 0.16f, size.height * 0.36f), Size(size.width * 0.16f, size.height * 0.42f), CornerRadius(12f, 12f))
            drawRoundRect(Color(0xFFEED3A5), Offset(size.width * 0.3f, size.height * 0.44f), Size(size.width * 0.4f, size.height * 0.34f), CornerRadius(14f, 14f))
            drawRoundRect(Color(0xFFE5C48F), Offset(size.width * 0.68f, size.height * 0.36f), Size(size.width * 0.16f, size.height * 0.42f), CornerRadius(12f, 12f))
            drawArc(Color(0xFF8C5A34), 180f, 180f, true, Offset(size.width * 0.42f, size.height * 0.56f), Size(size.width * 0.16f, size.height * 0.32f))
            drawMascotFace(mascot, Offset(size.width * 0.5f, size.height * 0.66f), size.minDimension * 0.15f)
        }

        SceneType.INVENTOR_PAINT_ROBOT -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFFFFF1D0), Color(0xFFFFF9EA))))
            drawRect(Color(0xFFDFC79F), Offset(0f, size.height * 0.78f), Size(size.width, size.height * 0.22f))
            // Friendly little painting robot
            drawRoundRect(SkyBlue, Offset(size.width * 0.16f, size.height * 0.42f), Size(size.minDimension * 0.26f, size.minDimension * 0.3f), CornerRadius(24f, 24f))
            drawCircle(SunnyYellow, size.minDimension * 0.04f, Offset(size.width * 0.24f, size.height * 0.52f))
            drawCircle(SunnyYellow, size.minDimension * 0.04f, Offset(size.width * 0.34f, size.height * 0.52f))
            // Rainbow painting canvas
            drawRoundRect(PureWhite, Offset(size.width * 0.46f, size.height * 0.28f), Size(size.width * 0.24f, size.height * 0.38f), CornerRadius(14f, 14f))
            drawCircle(CoralPink, size.minDimension * 0.06f, Offset(size.width * 0.58f, size.height * 0.42f))
            drawMascotFace(mascot, Offset(size.width * 0.78f, size.height * 0.62f), size.minDimension * 0.14f)
        }

        SceneType.INVENTOR_PAPER_PLANE -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF6BC2FF), Color(0xFFE3F6FF))))
            drawCircle(SunnyYellow, size.minDimension * 0.12f, Offset(size.width * 0.18f, size.height * 0.22f))
            drawRect(FreshGreen, Offset(0f, size.height * 0.74f), Size(size.width, size.height * 0.26f))
            // Colorful folded paper plane
            val plane = Path().apply {
                moveTo(size.width * 0.24f, size.height * 0.44f)
                lineTo(size.width * 0.64f, size.height * 0.34f)
                lineTo(size.width * 0.44f, size.height * 0.58f)
                close()
            }
            drawPath(plane, color = PureWhite)
            drawLine(CoralPink, Offset(size.width * 0.12f, size.height * 0.48f), Offset(size.width * 0.22f, size.height * 0.46f), 6f, StrokeCap.Round)
            drawMascotFace(mascot, Offset(size.width * 0.72f, size.height * 0.62f), size.minDimension * 0.15f)
        }

        SceneType.INVENTOR_SCIENCE_LAB -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFFECE9FF), Color(0xFFFFFBF2))))
            drawRect(Color(0xFF9C6B46), Offset(0f, size.height * 0.74f), Size(size.width, size.height * 0.26f))
            // Bubbling colorful science flasks
            drawCircle(SkyBlue, size.minDimension * 0.11f, Offset(size.width * 0.22f, size.height * 0.66f))
            drawCircle(CoralPink, size.minDimension * 0.1f, Offset(size.width * 0.42f, size.height * 0.67f))
            drawCircle(SunnyYellow.copy(alpha = 0.8f), 10f, Offset(size.width * 0.22f, size.height * 0.46f))
            drawCircle(FreshGreen.copy(alpha = 0.8f), 8f, Offset(size.width * 0.42f, size.height * 0.48f))
            drawMascotFace(mascot, Offset(size.width * 0.72f, size.height * 0.6f), size.minDimension * 0.16f)
        }

        SceneType.INVENTOR_FLYING_BIKE -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF79CEFF), Color(0xFFDDF5FF))))
            drawRect(FreshGreen, Offset(0f, size.height * 0.78f), Size(size.width, size.height * 0.22f))
            // Bicycle wheels & cheerful wings
            drawCircle(DeepNavy, size.minDimension * 0.09f, Offset(size.width * 0.24f, size.height * 0.56f), style = Stroke(width = 8f))
            drawCircle(DeepNavy, size.minDimension * 0.09f, Offset(size.width * 0.46f, size.height * 0.56f), style = Stroke(width = 8f))
            drawLine(WarmOrange, Offset(size.width * 0.24f, size.height * 0.56f), Offset(size.width * 0.46f, size.height * 0.56f), 10f, StrokeCap.Round)
            drawOval(SunnyYellow, Offset(size.width * 0.22f, size.height * 0.34f), Size(size.width * 0.26f, size.height * 0.12f))
            drawMascotFace(mascot, Offset(size.width * 0.72f, size.height * 0.58f), size.minDimension * 0.15f)
        }

        SceneType.NATURE_WATER_CYCLE -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF7FCEFF), Color(0xFFE7F9FF))))
            drawCircle(SunnyYellow, size.minDimension * 0.12f, Offset(size.width * 0.82f, size.height * 0.2f))
            // Fluffy rain cloud & smiling ocean
            drawCircle(PureWhite, size.minDimension * 0.14f, Offset(size.width * 0.32f, size.height * 0.28f))
            drawCircle(PureWhite, size.minDimension * 0.11f, Offset(size.width * 0.44f, size.height * 0.3f))
            listOf(0.28f, 0.36f, 0.44f).forEach { xf ->
                drawCircle(SkyBlue, 8f, Offset(size.width * xf, size.height * 0.48f))
            }
            drawRect(Color(0xFF2B8AD9), Offset(0f, size.height * 0.72f), Size(size.width, size.height * 0.28f))
            drawMascotFace(mascot, Offset(size.width * 0.72f, size.height * 0.62f), size.minDimension * 0.15f)
        }

        SceneType.NATURE_RAINBOW_PRISM -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF8CD5FF), Color(0xFFFFF5E4))))
            // Crystal prism triangle & colorful spectrum arc
            val prism = Path().apply {
                moveTo(size.width * 0.3f, size.height * 0.34f)
                lineTo(size.width * 0.46f, size.height * 0.62f)
                lineTo(size.width * 0.16f, size.height * 0.62f)
                close()
            }
            drawPath(prism, color = Color(0xFFC2F3FF))
            listOf(CoralPink, WarmOrange, SunnyYellow, FreshGreen, SkyBlue).forEachIndexed { i, col ->
                drawLine(col, Offset(size.width * 0.38f, size.height * 0.48f), Offset(size.width * 0.82f, size.height * (0.28f + i * 0.08f)), 10f, StrokeCap.Round)
            }
            drawMascotFace(mascot, Offset(size.width * 0.74f, size.height * 0.64f), size.minDimension * 0.14f)
        }

        SceneType.NATURE_SEED_SPROUT -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFFA2E8FF), Color(0xFFFFF8DF))))
            drawCircle(SunnyYellow, size.minDimension * 0.12f, Offset(size.width * 0.2f, size.height * 0.22f))
            drawRect(Color(0xFF8C5A34), Offset(0f, size.height * 0.72f), Size(size.width, size.height * 0.28f))
            // Little green sprout rising from soil
            drawLine(FreshGreen, Offset(size.width * 0.36f, size.height * 0.74f), Offset(size.width * 0.36f, size.height * 0.44f), 12f, StrokeCap.Round)
            drawOval(FreshGreen, Offset(size.width * 0.24f, size.height * 0.42f), Size(size.minDimension * 0.14f, size.minDimension * 0.08f))
            drawOval(Color(0xFF66D191), Offset(size.width * 0.36f, size.height * 0.46f), Size(size.minDimension * 0.14f, size.minDimension * 0.08f))
            drawMascotFace(mascot, Offset(size.width * 0.72f, size.height * 0.62f), size.minDimension * 0.15f)
        }

        SceneType.HERITAGE_FLYING_CARPET -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF1F2B6B), Color(0xFF6B53A8), Color(0xFFFFB26B))))
            drawSceneSparkleStars(14, StarGold)
            drawCircle(SunnyYellow, size.minDimension * 0.11f, Offset(size.width * 0.82f, size.height * 0.22f))
            // Ornate magical flying carpet with golden tassels
            drawRoundRect(
                color = CoralPink,
                topLeft = Offset(size.width * 0.16f, size.height * 0.56f),
                size = Size(size.width * 0.44f, size.height * 0.13f),
                cornerRadius = CornerRadius(18f, 18f)
            )
            drawRoundRect(
                color = StarGold,
                topLeft = Offset(size.width * 0.21f, size.height * 0.59f),
                size = Size(size.width * 0.34f, size.height * 0.07f),
                cornerRadius = CornerRadius(10f, 10f)
            )
            drawCircle(WarmOrange, 8f, Offset(size.width * 0.14f, size.height * 0.63f))
            drawCircle(WarmOrange, 8f, Offset(size.width * 0.62f, size.height * 0.63f))
            drawMascotFace(mascot, Offset(size.width * 0.38f, size.height * 0.44f), size.minDimension * 0.14f)
        }

        SceneType.HERITAGE_GOLD_FISH_SEA -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF7AD3FF), Color(0xFFFFE1A8))))
            drawCircle(SunnyYellow, size.minDimension * 0.12f, Offset(size.width * 0.18f, size.height * 0.22f))
            drawRect(Color(0xFF1B86C9), Offset(0f, size.height * 0.58f), Size(size.width, size.height * 0.42f))
            // Shimmering golden fish leaping over gentle waves
            drawOval(StarGold, Offset(size.width * 0.28f, size.height * 0.44f), Size(size.width * 0.24f, size.height * 0.14f))
            val tail = Path().apply {
                moveTo(size.width * 0.29f, size.height * 0.51f)
                lineTo(size.width * 0.2f, size.height * 0.43f)
                lineTo(size.width * 0.2f, size.height * 0.59f)
                close()
            }
            drawPath(tail, color = WarmOrange)
            drawCircle(PureWhite, 6f, Offset(size.width * 0.47f, size.height * 0.49f))
            drawMascotFace(mascot, Offset(size.width * 0.74f, size.height * 0.56f), size.minDimension * 0.15f)
        }

        SceneType.HERITAGE_BRASS_LANTERN -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF231D4E), Color(0xFF5D3A73))))
            drawSceneSparkleStars(12, StarGold)
            // Warm glowing heritage brass lantern
            drawCircle(SunnyYellow.copy(alpha = 0.28f), size.minDimension * 0.25f, Offset(size.width * 0.34f, size.height * 0.52f))
            drawRoundRect(
                color = WarmOrange,
                topLeft = Offset(size.width * 0.26f, size.height * 0.36f),
                size = Size(size.width * 0.16f, size.height * 0.28f),
                cornerRadius = CornerRadius(24f, 24f)
            )
            drawRoundRect(
                color = SunnyYellow,
                topLeft = Offset(size.width * 0.29f, size.height * 0.42f),
                size = Size(size.width * 0.1f, size.height * 0.16f),
                cornerRadius = CornerRadius(14f, 14f)
            )
            drawCircle(StarGold, 10f, Offset(size.width * 0.34f, size.height * 0.32f), style = Stroke(width = 6f))
            drawMascotFace(mascot, Offset(size.width * 0.72f, size.height * 0.58f), size.minDimension * 0.15f)
        }

        SceneType.HABIT_BRUSH_SPARKLE -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFFB3EEFF), Color(0xFFF3FCFF))))
            // Gleaming white tooth & cheerful toothbrush with mint foam
            drawRoundRect(
                color = PureWhite,
                topLeft = Offset(size.width * 0.22f, size.height * 0.34f),
                size = Size(size.width * 0.22f, size.height * 0.28f),
                cornerRadius = CornerRadius(32f, 32f)
            )
            drawLine(SkyBlue, Offset(size.width * 0.12f, size.height * 0.68f), Offset(size.width * 0.54f, size.height * 0.56f), 16f, StrokeCap.Round)
            drawRoundRect(
                color = FreshGreen,
                topLeft = Offset(size.width * 0.4f, size.height * 0.5f),
                size = Size(size.width * 0.13f, size.height * 0.08f),
                cornerRadius = CornerRadius(10f, 10f)
            )
            drawSceneSparkleStars(8, SunnyYellow)
            drawMascotFace(mascot, Offset(size.width * 0.73f, size.height * 0.58f), size.minDimension * 0.15f)
        }

        SceneType.HABIT_COLORFUL_FRUITS -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFFFFF4D6), Color(0xFFE9FBE9))))
            drawRect(Color(0xFFDDA15E), Offset(0f, size.height * 0.7f), Size(size.width, size.height * 0.3f))
            // Cheerful basket of red apple, orange, and banana
            drawOval(Color(0xFF9E6234), Offset(size.width * 0.16f, size.height * 0.56f), Size(size.width * 0.38f, size.height * 0.2f))
            drawCircle(CoralPink, size.minDimension * 0.09f, Offset(size.width * 0.26f, size.height * 0.52f))
            drawCircle(WarmOrange, size.minDimension * 0.09f, Offset(size.width * 0.36f, size.height * 0.48f))
            drawCircle(SunnyYellow, size.minDimension * 0.085f, Offset(size.width * 0.45f, size.height * 0.54f))
            drawCircle(FreshGreen, size.minDimension * 0.04f, Offset(size.width * 0.28f, size.height * 0.42f))
            drawMascotFace(mascot, Offset(size.width * 0.74f, size.height * 0.58f), size.minDimension * 0.15f)
        }

        SceneType.HABIT_SOAP_BUBBLES -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFFC5F2FF), Color(0xFFE6FAFF))))
            // Floating shiny soap bubbles and pastel soap bar
            listOf(
                Triple(0.22f, 0.34f, 0.09f),
                Triple(0.36f, 0.24f, 0.07f),
                Triple(0.48f, 0.42f, 0.1f),
                Triple(0.18f, 0.56f, 0.06f)
            ).forEach { (xf, yf, rf) ->
                val center = Offset(size.width * xf, size.height * yf)
                val r = size.minDimension * rf
                drawCircle(PureWhite.copy(alpha = 0.6f), r, center)
                drawCircle(SkyBlue, r, center, style = Stroke(width = 4f))
            }
            drawRoundRect(
                color = CoralPink,
                topLeft = Offset(size.width * 0.24f, size.height * 0.64f),
                size = Size(size.width * 0.24f, size.height * 0.12f),
                cornerRadius = CornerRadius(24f, 24f)
            )
            drawMascotFace(mascot, Offset(size.width * 0.74f, size.height * 0.58f), size.minDimension * 0.15f)
        }

        else -> {
            drawRect(Brush.verticalGradient(listOf(DeepPurple, SkyBlue)))
            drawSceneSparkleStars(12, SunnyYellow)
            drawMascotFace(mascot, Offset(size.width * 0.5f, size.height * 0.56f), size.minDimension * 0.16f)
        }
    }
}
