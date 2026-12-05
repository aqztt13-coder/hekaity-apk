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

internal fun DrawScope.drawSpaceSeaOrMysteryScene(
    sceneType: SceneType,
    mascot: MascotType
) {
    when (sceneType) {
        // --- Space Adventures ---
        SceneType.SPACE_LAUNCHPAD -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF1F1B4A), Color(0xFF47378A))))
            drawSceneSparkleStars(18, StarGold)
            // Launchpad ground
            drawOval(Color(0xFF6B7BA8), Offset(-size.width * 0.1f, size.height * 0.78f), Size(size.width * 1.2f, size.height * 0.35f))
            // Rocket on pad
            drawRocket(Offset(size.width * 0.36f, size.height * 0.45f), size.minDimension * 0.24f)
            drawMascotFace(mascot, Offset(size.width * 0.72f, size.height * 0.64f), size.minDimension * 0.14f)
        }

        SceneType.SPACE_ROCKET_FLIGHT -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF1A1642), Color(0xFF4E3D96))))
            drawSceneSparkleStars(22, SunnyYellow)
            // Ringed planet
            val pCenter = Offset(size.width * 0.22f, size.height * 0.28f)
            drawCircle(WarmOrange, size.minDimension * 0.14f, pCenter)
            drawOval(
                color = SunnyYellow.copy(alpha = 0.75f),
                topLeft = Offset(pCenter.x - size.minDimension * 0.24f, pCenter.y - size.minDimension * 0.05f),
                size = Size(size.minDimension * 0.48f, size.minDimension * 0.1f),
                style = Stroke(width = 7f)
            )
            drawRocket(Offset(size.width * 0.6f, size.height * 0.45f), size.minDimension * 0.24f)
            drawMascotFace(mascot, Offset(size.width * 0.76f, size.height * 0.68f), size.minDimension * 0.12f)
        }

        SceneType.SPACE_MOON_CRATER -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF1E1A46), Color(0xFF3A2E75))))
            drawSceneSparkleStars(16, PureWhite)
            // Silver moon surface
            drawOval(Color(0xFFDCE3F2), Offset(-size.width * 0.1f, size.height * 0.68f), Size(size.width * 1.2f, size.height * 0.45f))
            drawOval(Color(0xFFB5C0D9), Offset(size.width * 0.22f, size.height * 0.78f), Size(size.width * 0.16f, size.height * 0.08f))
            drawOval(Color(0xFFB5C0D9), Offset(size.width * 0.68f, size.height * 0.82f), Size(size.width * 0.14f, size.height * 0.07f))
            // Little friendly robot
            drawRoundRect(SkyBlue, Offset(size.width * 0.26f, size.height * 0.48f), Size(size.minDimension * 0.18f, size.minDimension * 0.2f), CornerRadius(14f, 14f))
            drawCircle(SunnyYellow, size.minDimension * 0.03f, Offset(size.width * 0.31f, size.height * 0.56f))
            drawCircle(SunnyYellow, size.minDimension * 0.03f, Offset(size.width * 0.37f, size.height * 0.56f))
            drawMascotFace(mascot, Offset(size.width * 0.64f, size.height * 0.58f), size.minDimension * 0.15f)
        }

        SceneType.SPACE_NEBULA_STARS -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF281952), Color(0xFF8E4AA8), Color(0xFFE56B9A))))
            drawCircle(SkyBlue.copy(alpha = 0.28f), size.minDimension * 0.38f, Offset(size.width * 0.3f, size.height * 0.4f))
            drawCircle(SunnyYellow.copy(alpha = 0.24f), size.minDimension * 0.32f, Offset(size.width * 0.72f, size.height * 0.35f))
            drawSceneSparkleStars(24, SunnyYellow)
            drawMascotFace(mascot, Offset(size.width * 0.5f, size.height * 0.6f), size.minDimension * 0.17f)
        }

        SceneType.SPACE_PLANET_GARDEN -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF232059), Color(0xFF456D8F))))
            drawSceneSparkleStars(14, StarGold)
            drawOval(FreshGreen, Offset(-size.width * 0.1f, size.height * 0.68f), Size(size.width * 1.2f, size.height * 0.45f))
            // Glowing space flowers
            listOf(0.2f to CoralPink, 0.35f to SunnyYellow, 0.76f to SkyBlue, 0.86f to CoralPink).forEach { (xf, c) ->
                drawLine(Color(0xFF9DF0B8), Offset(size.width * xf, size.height * 0.78f), Offset(size.width * xf, size.height * 0.62f), 6f)
                drawCircle(c, size.minDimension * 0.055f, Offset(size.width * xf, size.height * 0.6f))
            }
            drawMascotFace(mascot, Offset(size.width * 0.52f, size.height * 0.62f), size.minDimension * 0.16f)
        }

        SceneType.SPACE_STAR_STATION -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF1B1945), Color(0xFF4E4099))))
            drawSceneSparkleStars(18, StarGold)
            drawRoundRect(Color(0xFFE9ECFA), Offset(size.width * 0.22f, size.height * 0.42f), Size(size.width * 0.56f, size.height * 0.28f), CornerRadius(32f, 32f))
            drawCircle(SkyBlue, size.minDimension * 0.09f, Offset(size.width * 0.36f, size.height * 0.56f))
            drawCircle(SunnyYellow, size.minDimension * 0.09f, Offset(size.width * 0.64f, size.height * 0.56f))
            drawMascotFace(mascot, Offset(size.width * 0.5f, size.height * 0.64f), size.minDimension * 0.15f)
        }

        SceneType.SPACE_COLOR_PLANET -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF201854), Color(0xFF5D3A9B))))
            drawSceneSparkleStars(20, PureWhite)
            // Colorful rainbow-striped planet
            val planetCenter = Offset(size.width * 0.34f, size.height * 0.46f)
            val pr = size.minDimension * 0.23f
            drawCircle(CoralPink, pr, planetCenter)
            drawOval(SunnyYellow.copy(alpha = 0.85f), Offset(planetCenter.x - pr * 0.85f, planetCenter.y - pr * 0.35f), Size(pr * 1.7f, pr * 0.45f))
            drawOval(SkyBlue.copy(alpha = 0.85f), Offset(planetCenter.x - pr * 0.72f, planetCenter.y + pr * 0.15f), Size(pr * 1.44f, pr * 0.35f))
            drawCircle(FreshGreen, size.minDimension * 0.06f, Offset(size.width * 0.78f, size.height * 0.26f))
            drawMascotFace(mascot, Offset(size.width * 0.72f, size.height * 0.64f), size.minDimension * 0.15f)
        }

        SceneType.SPACE_METEOR_SHOWER -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF14113A), Color(0xFF3E2D7D))))
            drawSceneSparkleStars(22, StarGold)
            // Shooting stars with glowing tails
            listOf(
                Triple(0.18f, 0.22f, SunnyYellow),
                Triple(0.48f, 0.16f, CoralPink),
                Triple(0.75f, 0.28f, SkyBlue)
            ).forEach { (xf, yf, tint) ->
                val head = Offset(size.width * xf, size.height * yf)
                val tail = Offset(head.x + size.width * 0.16f, head.y - size.height * 0.1f)
                drawLine(tint.copy(alpha = 0.65f), tail, head, strokeWidth = 8f, cap = StrokeCap.Round)
                drawCircle(PureWhite, 10f, head)
            }
            drawOval(Color(0xFF6B5BA8), Offset(-size.width * 0.1f, size.height * 0.78f), Size(size.width * 1.2f, size.height * 0.35f))
            drawMascotFace(mascot, Offset(size.width * 0.5f, size.height * 0.64f), size.minDimension * 0.16f)
        }

        SceneType.SPACE_ASTRONAUT_WALK -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF1B194D), Color(0xFF375996))))
            drawSceneSparkleStars(20, SunnyYellow)
            // Distant Earth glow
            drawCircle(SkyBlue, size.minDimension * 0.17f, Offset(size.width * 0.22f, size.height * 0.3f))
            drawCircle(FreshGreen, size.minDimension * 0.07f, Offset(size.width * 0.24f, size.height * 0.27f))
            // Space visor bubble around mascot
            val mCenter = Offset(size.width * 0.62f, size.height * 0.56f)
            drawCircle(PureWhite.copy(alpha = 0.3f), size.minDimension * 0.22f, mCenter)
            drawCircle(PureWhite, size.minDimension * 0.22f, mCenter, style = Stroke(width = 6f))
            drawMascotFace(mascot, mCenter, size.minDimension * 0.15f)
        }

        // --- Deep Sea Mysteries ---
        SceneType.SEA_SUBMARINE_DIVE -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF4FB3F6), Color(0xFF1F66B3))))
            // Bubbles
            listOf(0.18f to 0.24f, 0.26f to 0.38f, 0.8f to 0.22f, 0.85f to 0.42f).forEach { (x, y) ->
                drawCircle(PureWhite.copy(alpha = 0.4f), size.minDimension * 0.045f, Offset(size.width * x, size.height * y))
            }
            // Yellow submarine
            val subCenter = Offset(size.width * 0.44f, size.height * 0.52f)
            drawRoundRect(SunnyYellow, Offset(subCenter.x - size.minDimension * 0.3f, subCenter.y - size.minDimension * 0.16f), Size(size.minDimension * 0.6f, size.minDimension * 0.32f), CornerRadius(60f, 60f))
            drawCircle(Color(0xFFDFF6FF), size.minDimension * 0.08f, Offset(subCenter.x - size.minDimension * 0.1f, subCenter.y))
            drawCircle(Color(0xFFDFF6FF), size.minDimension * 0.08f, Offset(subCenter.x + size.minDimension * 0.1f, subCenter.y))
            drawMascotFace(mascot, Offset(size.width * 0.74f, size.height * 0.64f), size.minDimension * 0.14f)
        }

        SceneType.SEA_CORAL_PALACE -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF39A2EC), Color(0xFF1B5B9E))))
            // Sandy floor
            drawRect(Color(0xFFF6D99C), Offset(0f, size.height * 0.78f), Size(size.width, size.height * 0.22f))
            // Colorful corals
            drawCircle(CoralPink, size.minDimension * 0.14f, Offset(size.width * 0.18f, size.height * 0.72f))
            drawCircle(WarmOrange, size.minDimension * 0.11f, Offset(size.width * 0.82f, size.height * 0.74f))
            drawCircle(FreshGreen, size.minDimension * 0.09f, Offset(size.width * 0.72f, size.height * 0.78f))
            drawMascotFace(mascot, Offset(size.width * 0.5f, size.height * 0.58f), size.minDimension * 0.16f)
        }

        SceneType.SEA_PEARL_CAVE -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF1F4D8F), Color(0xFF142D5C))))
            // Glowing pearl aura
            val pearlCenter = Offset(size.width * 0.32f, size.height * 0.62f)
            drawCircle(Color(0xFF8BF3FF).copy(alpha = 0.28f), size.minDimension * 0.24f, pearlCenter)
            drawCircle(PureWhite, size.minDimension * 0.1f, pearlCenter)
            drawMascotFace(mascot, Offset(size.width * 0.66f, size.height * 0.6f), size.minDimension * 0.16f)
        }

        SceneType.SEA_SUNKEN_SHIP -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF3B97DF), Color(0xFF1C4F8F))))
            drawRect(Color(0xFFEED39B), Offset(0f, size.height * 0.78f), Size(size.width, size.height * 0.22f))
            // Wooden ship hull
            val ship = Path().apply {
                moveTo(size.width * 0.14f, size.height * 0.58f)
                lineTo(size.width * 0.56f, size.height * 0.64f)
                lineTo(size.width * 0.48f, size.height * 0.82f)
                lineTo(size.width * 0.2f, size.height * 0.78f)
                close()
            }
            drawPath(ship, color = Color(0xFF8C5A34))
            drawMascotFace(mascot, Offset(size.width * 0.7f, size.height * 0.6f), size.minDimension * 0.15f)
        }

        SceneType.SEA_WHALE_SONG -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF3D9FE8), Color(0xFF235CA8))))
            // Friendly blue whale silhouette
            drawOval(Color(0xFF6CC4FF), Offset(size.width * 0.12f, size.height * 0.42f), Size(size.width * 0.56f, size.height * 0.34f))
            drawCircle(DeepNavy, size.minDimension * 0.025f, Offset(size.width * 0.24f, size.height * 0.56f))
            drawCircle(PureWhite.copy(alpha = 0.65f), size.minDimension * 0.045f, Offset(size.width * 0.34f, size.height * 0.28f))
            drawMascotFace(mascot, Offset(size.width * 0.76f, size.height * 0.62f), size.minDimension * 0.14f)
        }

        SceneType.SEA_TREASURE_GARDEN -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF4BBDF5), Color(0xFF287BC9))))
            drawRect(Color(0xFFF6D99C), Offset(0f, size.height * 0.76f), Size(size.width, size.height * 0.24f))
            drawCircle(CoralPink, size.minDimension * 0.11f, Offset(size.width * 0.2f, size.height * 0.72f))
            drawCircle(SunnyYellow, size.minDimension * 0.11f, Offset(size.width * 0.8f, size.height * 0.72f))
            drawCircle(FreshGreen, size.minDimension * 0.1f, Offset(size.width * 0.35f, size.height * 0.76f))
            drawMascotFace(mascot, Offset(size.width * 0.54f, size.height * 0.58f), size.minDimension * 0.16f)
        }

        SceneType.SEA_DOLPHIN_JUMP -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF8BD8FF), Color(0xFFDAF5FF))))
            drawCircle(SunnyYellow, size.minDimension * 0.12f, Offset(size.width * 0.82f, size.height * 0.2f))
            // Ocean waves
            drawRect(Color(0xFF2B8AD9), Offset(0f, size.height * 0.64f), Size(size.width, size.height * 0.36f))
            // Playful arcing dolphin silhouette
            drawArc(
                color = Color(0xFF4FB8FF),
                startAngle = 195f,
                sweepAngle = 150f,
                useCenter = false,
                topLeft = Offset(size.width * 0.18f, size.height * 0.28f),
                size = Size(size.width * 0.42f, size.height * 0.5f),
                style = Stroke(width = 34f, cap = StrokeCap.Round)
            )
            drawCircle(PureWhite, size.minDimension * 0.03f, Offset(size.width * 0.26f, size.height * 0.42f))
            drawMascotFace(mascot, Offset(size.width * 0.72f, size.height * 0.62f), size.minDimension * 0.14f)
        }

        SceneType.SEA_CORAL_CITY -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF2A91E0), Color(0xFF174B8C))))
            drawRect(Color(0xFFF6D99C), Offset(0f, size.height * 0.78f), Size(size.width, size.height * 0.22f))
            // Glowing underwater domes
            drawArc(Color(0xFFA2F3FF).copy(alpha = 0.65f), 180f, 180f, true, Offset(size.width * 0.12f, size.height * 0.54f), Size(size.width * 0.28f, size.height * 0.48f))
            drawArc(CoralPink.copy(alpha = 0.75f), 180f, 180f, true, Offset(size.width * 0.62f, size.height * 0.58f), Size(size.width * 0.26f, size.height * 0.4f))
            drawCircle(SunnyYellow, size.minDimension * 0.05f, Offset(size.width * 0.26f, size.height * 0.68f))
            drawMascotFace(mascot, Offset(size.width * 0.5f, size.height * 0.6f), size.minDimension * 0.15f)
        }

        SceneType.SEA_GLOWING_JELLYFISH -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF1E3B7A), Color(0xFF11204A))))
            // Luminous jellyfish domes
            listOf(Triple(0.24f, 0.34f, CoralPink), Triple(0.76f, 0.3f, Color(0xFF8CF3FF))).forEach { (xf, yf, col) ->
                val cx = size.width * xf
                val cy = size.height * yf
                drawCircle(col.copy(alpha = 0.25f), size.minDimension * 0.18f, Offset(cx, cy))
                drawArc(col, 180f, 180f, true, Offset(cx - 42f, cy - 34f), Size(84f, 68f))
                drawLine(col.copy(alpha = 0.8f), Offset(cx - 20f, cy), Offset(cx - 24f, cy + 68f), 5f, StrokeCap.Round)
                drawLine(col.copy(alpha = 0.8f), Offset(cx, cy), Offset(cx, cy + 78f), 5f, StrokeCap.Round)
                drawLine(col.copy(alpha = 0.8f), Offset(cx + 20f, cy), Offset(cx + 24f, cy + 68f), 5f, StrokeCap.Round)
            }
            drawMascotFace(mascot, Offset(size.width * 0.5f, size.height * 0.64f), size.minDimension * 0.16f)
        }

        // --- Mystery Forest & Bedtime Extras ---
        SceneType.FOREST_GLOW_MUSHROOMS -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF274A4E), Color(0xFF3F7D6A))))
            drawSceneSparkleStars(12, SunnyYellow)
            // Glowing mushrooms
            listOf(0.22f to CoralPink, 0.78f to SunnyYellow).forEach { (xf, col) ->
                drawRoundRect(PureWhite, Offset(size.width * xf - 12f, size.height * 0.62f), Size(24f, size.height * 0.24f), CornerRadius(10f, 10f))
                drawArc(col, 180f, 180f, true, Offset(size.width * xf - 44f, size.height * 0.5f), Size(88f, 64f))
            }
            drawMascotFace(mascot, Offset(size.width * 0.5f, size.height * 0.62f), size.minDimension * 0.16f)
        }

        SceneType.FOREST_FOG_BRIDGE -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF9AD9C8), Color(0xFFE2F7EE))))
            drawRect(SkyBlue, Offset(0f, size.height * 0.72f), Size(size.width, size.height * 0.28f))
            // Hanging wooden bridge
            drawRoundRect(Color(0xFF9B643B), Offset(size.width * 0.1f, size.height * 0.58f), Size(size.width * 0.8f, size.height * 0.1f), CornerRadius(16f, 16f))
            drawLine(Color(0xFF704223), Offset(size.width * 0.12f, size.height * 0.42f), Offset(size.width * 0.88f, size.height * 0.42f), 6f)
            drawMascotFace(mascot, Offset(size.width * 0.5f, size.height * 0.48f), size.minDimension * 0.15f)
        }

        SceneType.FOREST_CRYSTAL_CAVE -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF302B63), Color(0xFF4F5D99))))
            drawSceneSparkleStars(14, Color(0xFF91F5FF))
            drawCircle(Color(0xFF91F5FF).copy(alpha = 0.35f), size.minDimension * 0.22f, Offset(size.width * 0.26f, size.height * 0.58f))
            drawMascotFace(mascot, Offset(size.width * 0.62f, size.height * 0.6f), size.minDimension * 0.16f)
        }

        SceneType.FOREST_TREEHOUSE -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF9AE0FF), Color(0xFFEBFBF1))))
            drawRect(Color(0xFF7E5233), Offset(size.width * 0.38f, size.height * 0.35f), Size(size.width * 0.24f, size.height * 0.65f))
            drawCircle(FreshGreen, size.minDimension * 0.38f, Offset(size.width * 0.5f, size.height * 0.28f))
            drawRoundRect(WarmOrange, Offset(size.width * 0.28f, size.height * 0.42f), Size(size.width * 0.44f, size.height * 0.28f), CornerRadius(20f, 20f))
            drawMascotFace(mascot, Offset(size.width * 0.5f, size.height * 0.56f), size.minDimension * 0.14f)
        }

        SceneType.FOREST_TREASURE_MAP -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF83D9B5), Color(0xFFE8FAEE))))
            drawRect(Color(0xFF4CAF7C), Offset(0f, size.height * 0.72f), Size(size.width, size.height * 0.28f))
            // Ancient scroll map
            drawRoundRect(Color(0xFFFFECC2), Offset(size.width * 0.14f, size.height * 0.34f), Size(size.width * 0.36f, size.height * 0.32f), CornerRadius(18f, 18f))
            drawLine(WarmOrange, Offset(size.width * 0.2f, size.height * 0.54f), Offset(size.width * 0.36f, size.height * 0.44f), 6f, StrokeCap.Round)
            drawCircle(CoralPink, 10f, Offset(size.width * 0.4f, size.height * 0.42f))
            drawMascotFace(mascot, Offset(size.width * 0.68f, size.height * 0.58f), size.minDimension * 0.16f)
        }

        SceneType.FOREST_TALKING_TREE -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF91D9FF), Color(0xFFE6FAEE))))
            drawRect(Color(0xFF4CAF7C), Offset(0f, size.height * 0.76f), Size(size.width, size.height * 0.24f))
            // Friendly wise oak tree
            drawRoundRect(Color(0xFF8B5836), Offset(size.width * 0.22f, size.height * 0.44f), Size(size.width * 0.22f, size.height * 0.4f), CornerRadius(20f, 20f))
            drawCircle(FreshGreen, size.minDimension * 0.28f, Offset(size.width * 0.33f, size.height * 0.34f))
            drawCircle(SunnyYellow, size.minDimension * 0.04f, Offset(size.width * 0.27f, size.height * 0.26f))
            drawCircle(PureWhite, 8f, Offset(size.width * 0.29f, size.height * 0.58f))
            drawCircle(PureWhite, 8f, Offset(size.width * 0.37f, size.height * 0.58f))
            drawMascotFace(mascot, Offset(size.width * 0.68f, size.height * 0.64f), size.minDimension * 0.15f)
        }

        SceneType.FOREST_MYSTERY_TRACKS -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF2B4B54), Color(0xFF4D8A74))))
            drawSceneSparkleStars(12, SunnyYellow)
            drawRect(Color(0xFF396B59), Offset(0f, size.height * 0.7f), Size(size.width, size.height * 0.3f))
            // Glowing pawprint trail
            listOf(0.18f to 0.84f, 0.32f to 0.78f, 0.48f to 0.82f).forEach { (xf, yf) ->
                drawCircle(SunnyYellow.copy(alpha = 0.85f), 11f, Offset(size.width * xf, size.height * yf))
                drawCircle(SunnyYellow.copy(alpha = 0.85f), 5f, Offset(size.width * xf - 12f, size.height * yf - 12f))
                drawCircle(SunnyYellow.copy(alpha = 0.85f), 5f, Offset(size.width * xf + 12f, size.height * yf - 12f))
            }
            drawMascotFace(mascot, Offset(size.width * 0.72f, size.height * 0.58f), size.minDimension * 0.16f)
        }

        SceneType.ANIMAL_MEADOW_RACE -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF7FCEFF), Color(0xFFE7F9FF))))
            drawCircle(SunnyYellow, size.minDimension * 0.12f, Offset(size.width * 0.18f, size.height * 0.22f))
            drawRect(FreshGreen, Offset(0f, size.height * 0.66f), Size(size.width, size.height * 0.34f))
            // Finish ribbon poles
            drawLine(WarmOrange, Offset(size.width * 0.76f, size.height * 0.38f), Offset(size.width * 0.76f, size.height * 0.76f), 8f, StrokeCap.Round)
            drawRoundRect(CoralPink, Offset(size.width * 0.48f, size.height * 0.4f), Size(size.width * 0.28f, size.height * 0.08f), CornerRadius(10f, 10f))
            drawMascotFace(mascot, Offset(size.width * 0.34f, size.height * 0.64f), size.minDimension * 0.15f)
        }

        SceneType.ANIMAL_BEE_HIVE -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFFFFDF8A), Color(0xFFFFF8DF))))
            drawRect(Color(0xFF63C47E), Offset(0f, size.height * 0.72f), Size(size.width, size.height * 0.28f))
            // Golden beehive hanging on branch
            drawLine(Color(0xFF7D4E2D), Offset(0f, size.height * 0.24f), Offset(size.width * 0.46f, size.height * 0.28f), 14f, StrokeCap.Round)
            drawOval(SunnyYellow, Offset(size.width * 0.22f, size.height * 0.28f), Size(size.minDimension * 0.22f, size.minDimension * 0.26f))
            drawOval(WarmOrange, Offset(size.width * 0.24f, size.height * 0.37f), Size(size.minDimension * 0.18f, size.minDimension * 0.05f))
            // Friendly little bee
            drawCircle(SunnyYellow, 14f, Offset(size.width * 0.56f, size.height * 0.36f))
            drawCircle(DeepNavy, 6f, Offset(size.width * 0.56f, size.height * 0.36f))
            drawMascotFace(mascot, Offset(size.width * 0.68f, size.height * 0.62f), size.minDimension * 0.16f)
        }

        SceneType.BEDTIME_MOON_BOAT -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF231C52), Color(0xFF534399))))
            drawSceneSparkleStars(18, StarGold)
            // Crescent boat
            val boatCenter = Offset(size.width * 0.5f, size.height * 0.58f)
            drawArc(SunnyYellow, 15f, 150f, false, Offset(boatCenter.x - 120f, boatCenter.y - 60f), Size(240f, 150f), style = Stroke(width = 36f, cap = StrokeCap.Round))
            drawMascotFace(mascot, Offset(size.width * 0.5f, size.height * 0.54f), size.minDimension * 0.15f)
        }

        SceneType.BEDTIME_HAMMOCK -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF2C2361), Color(0xFF6352A8))))
            drawSceneSparkleStars(16, SunnyYellow)
            drawArc(CoralPink, 10f, 160f, false, Offset(size.width * 0.15f, size.height * 0.36f), Size(size.width * 0.7f, size.height * 0.42f), style = Stroke(width = 24f, cap = StrokeCap.Round))
            drawMascotFace(mascot, Offset(size.width * 0.5f, size.height * 0.56f), size.minDimension * 0.15f)
        }

        SceneType.BEDTIME_SLEEP_TRAIN -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF211B4E), Color(0xFF56479C))))
            drawSceneSparkleStars(18, StarGold)
            // Soft cloud-train carriages
            drawRoundRect(SkyBlue, Offset(size.width * 0.12f, size.height * 0.52f), Size(size.width * 0.28f, size.height * 0.18f), CornerRadius(24f, 24f))
            drawRoundRect(CoralPink, Offset(size.width * 0.44f, size.height * 0.54f), Size(size.width * 0.24f, size.height * 0.16f), CornerRadius(22f, 22f))
            listOf(0.18f, 0.34f, 0.5f, 0.62f).forEach { xf ->
                drawCircle(SunnyYellow, size.minDimension * 0.045f, Offset(size.width * xf, size.height * 0.72f))
            }
            drawMascotFace(mascot, Offset(size.width * 0.76f, size.height * 0.58f), size.minDimension * 0.14f)
        }

        SceneType.BEDTIME_MAGIC_PILLOW -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF2D2263), Color(0xFF795EC2))))
            drawSceneSparkleStars(20, PureWhite)
            // Fluffy glowing pillow
            drawRoundRect(Color(0xFFFFD8EC), Offset(size.width * 0.18f, size.height * 0.52f), Size(size.width * 0.64f, size.height * 0.26f), CornerRadius(48f, 48f))
            drawCircle(SunnyYellow.copy(alpha = 0.25f), size.minDimension * 0.24f, Offset(size.width * 0.5f, size.height * 0.55f))
            drawMascotFace(mascot, Offset(size.width * 0.5f, size.height * 0.54f), size.minDimension * 0.16f)
        }

        SceneType.VALUES_ART_CLASS -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFFFFEAB5), Color(0xFFFFF8E8))))
            drawRect(Color(0xFFDFC79F), Offset(0f, size.height * 0.78f), Size(size.width, size.height * 0.22f))
            // Wooden easel & colorful canvas
            drawRoundRect(PureWhite, Offset(size.width * 0.18f, size.height * 0.28f), Size(size.width * 0.34f, size.height * 0.38f), CornerRadius(18f, 18f))
            drawCircle(CoralPink, size.minDimension * 0.07f, Offset(size.width * 0.29f, size.height * 0.42f))
            drawCircle(SkyBlue, size.minDimension * 0.06f, Offset(size.width * 0.41f, size.height * 0.48f))
            drawCircle(SunnyYellow, size.minDimension * 0.05f, Offset(size.width * 0.32f, size.height * 0.54f))
            drawMascotFace(mascot, Offset(size.width * 0.7f, size.height * 0.62f), size.minDimension * 0.16f)
        }

        SceneType.VALUES_NEIGHBORHOOD_GARDEN -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF8CD5FF), Color(0xFFEBFBF2))))
            drawCircle(SunnyYellow, size.minDimension * 0.11f, Offset(size.width * 0.84f, size.height * 0.2f))
            drawRect(FreshGreen, Offset(0f, size.height * 0.68f), Size(size.width, size.height * 0.32f))
            // Park bench & colorful flower row
            drawRoundRect(Color(0xFFA06436), Offset(size.width * 0.14f, size.height * 0.58f), Size(size.width * 0.34f, size.height * 0.12f), CornerRadius(12f, 12f))
            listOf(0.22f to CoralPink, 0.34f to SunnyYellow, 0.78f to CoralPink, 0.88f to SkyBlue).forEach { (xf, col) ->
                drawCircle(col, size.minDimension * 0.045f, Offset(size.width * xf, size.height * 0.78f))
            }
            drawMascotFace(mascot, Offset(size.width * 0.64f, size.height * 0.6f), size.minDimension * 0.16f)
        }

        SceneType.TIME_MACHINE_PORTAL -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF201854), Color(0xFF4F3E9E))))
            drawSceneSparkleStars(18, SunnyYellow)
            val portal = Offset(size.width * 0.36f, size.height * 0.52f)
            drawCircle(SkyBlue.copy(alpha = 0.28f), size.minDimension * 0.28f, portal)
            drawCircle(SunnyYellow, size.minDimension * 0.2f, portal, style = Stroke(width = 8f))
            drawCircle(CoralPink, size.minDimension * 0.12f, portal, style = Stroke(width = 6f))
            drawMascotFace(mascot, Offset(size.width * 0.72f, size.height * 0.6f), size.minDimension * 0.15f)
        }

        SceneType.BUTTERFLY_VALLEY -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFFA2E8FF), Color(0xFFFFF5E4))))
            drawRect(FreshGreen, Offset(0f, size.height * 0.7f), Size(size.width, size.height * 0.3f))
            listOf(Triple(0.24f, 0.34f, CoralPink), Triple(0.45f, 0.24f, SunnyYellow), Triple(0.76f, 0.32f, SkyBlue)).forEach { (xf, yf, col) ->
                val c = Offset(size.width * xf, size.height * yf)
                drawCircle(col, 16f, Offset(c.x - 14f, c.y))
                drawCircle(col, 16f, Offset(c.x + 14f, c.y))
                drawCircle(DeepNavy, 6f, c)
            }
            drawMascotFace(mascot, Offset(size.width * 0.54f, size.height * 0.62f), size.minDimension * 0.16f)
        }

        SceneType.SECRET_LIBRARY_HALL -> {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF3A2D73), Color(0xFF6B53A8))))
            drawSceneSparkleStars(14, StarGold)
            // Golden bookshelves
            listOf(0.14f to WarmOrange, 0.26f to SkyBlue, 0.38f to CoralPink, 0.76f to FreshGreen).forEach { (xf, col) ->
                drawRoundRect(col, Offset(size.width * xf, size.height * 0.32f), Size(size.width * 0.08f, size.height * 0.36f), CornerRadius(10f, 10f))
            }
            drawRect(Color(0xFF8C5A34), Offset(0f, size.height * 0.68f), Size(size.width, size.height * 0.32f))
            drawMascotFace(mascot, Offset(size.width * 0.58f, size.height * 0.62f), size.minDimension * 0.16f)
        }

        else -> drawDinosaurOrTimeScene(sceneType, mascot)
    }
}

private fun DrawScope.drawRocket(center: Offset, radius: Float) {
    // Flame
    val flame = Path().apply {
        moveTo(center.x - radius * 0.25f, center.y + radius * 0.65f)
        lineTo(center.x, center.y + radius * 1.25f)
        lineTo(center.x + radius * 0.25f, center.y + radius * 0.65f)
        close()
    }
    drawPath(flame, color = WarmOrange)
    // Body
    drawRoundRect(
        color = PureWhite,
        topLeft = Offset(center.x - radius * 0.42f, center.y - radius * 0.75f),
        size = Size(radius * 0.84f, radius * 1.45f),
        cornerRadius = CornerRadius(radius * 0.42f, radius * 0.42f)
    )
    // Nose cone
    val nose = Path().apply {
        moveTo(center.x - radius * 0.4f, center.y - radius * 0.45f)
        lineTo(center.x, center.y - radius * 1.05f)
        lineTo(center.x + radius * 0.4f, center.y - radius * 0.45f)
        close()
    }
    drawPath(nose, color = CoralPink)
    // Window
    drawCircle(SkyBlue, radius * 0.22f, Offset(center.x, center.y - radius * 0.08f))
}

internal fun DrawScope.drawSceneSparkleStars(count: Int, tint: Color) {
    for (i in 0 until count) {
        val x = ((i * 73 + 19) % 92 + 4) / 100f * size.width
        val y = ((i * 41 + 11) % 48 + 7) / 100f * size.height
        val r = if (i % 3 == 0) 7f else 4f
        drawCircle(tint.copy(alpha = if (i % 2 == 0) 0.95f else 0.6f), r, Offset(x, y))
    }
}
