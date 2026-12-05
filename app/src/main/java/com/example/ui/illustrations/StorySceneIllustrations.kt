package com.example.ui.illustrations

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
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
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun StorySceneIllustration(
    sceneType: SceneType,
    mascot: MascotType,
    contentDescriptionText: String,
    modifier: Modifier = Modifier
) {
    Canvas(
        modifier = modifier
            .fillMaxSize()
            .semantics { contentDescription = contentDescriptionText }
    ) {
        when (sceneType) {
            // Story 1: Hot Air Balloon Adventure
            SceneType.BALLOON_TAKEOFF -> {
                drawSkyGradient(Color(0xFF7CC0FF), Color(0xFFDFF4FF))
                drawSun(Offset(size.width * 0.84f, size.height * 0.2f), size.minDimension * 0.13f)
                drawFluffyCloud(Offset(size.width * 0.2f, size.height * 0.22f), size.width * 0.16f)
                drawRollingHills(Color(0xFF7CD18E), Color(0xFF4CAF7C))
                drawHotAirBalloon(Offset(size.width * 0.5f, size.height * 0.44f), size.minDimension * 0.25f)
                drawMascotFace(MascotType.RABBIT, Offset(size.width * 0.46f, size.height * 0.65f), size.minDimension * 0.08f)
                drawMascotFace(MascotType.FOX, Offset(size.width * 0.55f, size.height * 0.66f), size.minDimension * 0.08f)
            }

            SceneType.BALLOON_CLOUDS, SceneType.CLOUD_CITY -> {
                drawSkyGradient(Color(0xFF5A9BF6), Color(0xFFCAE7FF))
                drawSparkleStars(count = 8, tint = SunnyYellow)
                drawFluffyCloud(Offset(size.width * 0.22f, size.height * 0.78f), size.width * 0.28f)
                drawFluffyCloud(Offset(size.width * 0.78f, size.height * 0.76f), size.width * 0.3f)
                drawFluffyCloud(Offset(size.width * 0.52f, size.height * 0.88f), size.width * 0.34f)
                drawHotAirBalloon(Offset(size.width * 0.42f, size.height * 0.38f), size.minDimension * 0.23f)
                drawMascotFace(mascot, Offset(size.width * 0.74f, size.height * 0.58f), size.minDimension * 0.13f)
            }

            SceneType.BALLOON_RAINBOW_STORM -> {
                drawSkyGradient(Color(0xFF6B9EE8), Color(0xFFFDEBC8))
                drawRainbowArc(Offset(size.width * 0.5f, size.height * 0.92f), size.width * 0.45f)
                drawFluffyCloud(Offset(size.width * 0.24f, size.height * 0.26f), size.width * 0.2f, Color(0xFFDDE6F2))
                drawHotAirBalloon(Offset(size.width * 0.62f, size.height * 0.42f), size.minDimension * 0.22f)
                drawMascotFace(mascot, Offset(size.width * 0.28f, size.height * 0.66f), size.minDimension * 0.12f)
            }

            SceneType.BALLOON_VALLEY_RESCUE -> {
                drawSkyGradient(Color(0xFF8CD3FF), Color(0xFFFFF5DC))
                drawRollingHills(Color(0xFF6BC983), Color(0xFF3E9C67))
                drawStoryTree(Offset(size.width * 0.76f, size.height * 0.72f), size.minDimension * 0.28f)
                drawFlowerDots()
                drawMascotFace(mascot, Offset(size.width * 0.34f, size.height * 0.64f), size.minDimension * 0.15f)
                // Little yellow bird near tree
                drawCircle(SunnyYellow, size.minDimension * 0.06f, Offset(size.width * 0.62f, size.height * 0.46f))
                drawCircle(DeepNavy, size.minDimension * 0.015f, Offset(size.width * 0.6f, size.height * 0.45f))
            }

            SceneType.BALLOON_SUNSET_HOME -> {
                drawSkyGradient(Color(0xFFF2993A), Color(0xFFFFD89C))
                drawSun(Offset(size.width * 0.5f, size.height * 0.62f), size.minDimension * 0.22f, Color(0xFFFFE57F))
                drawRollingHills(Color(0xFF5D9E6E), Color(0xFF3C7C53))
                drawCozyHouse(Offset(size.width * 0.26f, size.height * 0.68f), size.minDimension * 0.2f)
                drawHotAirBalloon(Offset(size.width * 0.72f, size.height * 0.36f), size.minDimension * 0.18f)
                drawMascotFace(mascot, Offset(size.width * 0.52f, size.height * 0.76f), size.minDimension * 0.12f)
            }

            // Story 2: Bedtime Cloud
            SceneType.BEDTIME_WINDOW -> {
                drawSkyGradient(Color(0xFF2F2863), Color(0xFF5E4EA5))
                drawCrescentMoon(Offset(size.width * 0.24f, size.height * 0.26f), size.minDimension * 0.14f)
                drawSparkleStars(count = 14, tint = StarGold)
                // Cozy window sill
                drawRoundRect(
                    color = Color(0xFF8C6239),
                    topLeft = Offset(0f, size.height * 0.78f),
                    size = Size(size.width, size.height * 0.22f),
                    cornerRadius = CornerRadius(12f, 12f)
                )
                drawMascotFace(MascotType.BEAR, Offset(size.width * 0.55f, size.height * 0.63f), size.minDimension * 0.18f)
            }

            SceneType.BEDTIME_CLOUD_RIDE -> {
                drawSkyGradient(Color(0xFF3B317A), Color(0xFF7D6BD0))
                drawCrescentMoon(Offset(size.width * 0.8f, size.height * 0.22f), size.minDimension * 0.13f)
                drawSparkleStars(count = 12, tint = StarGold)
                drawFluffyCloud(Offset(size.width * 0.48f, size.height * 0.68f), size.width * 0.38f, Color(0xFFF6F4FF))
                drawMascotFace(MascotType.BEAR, Offset(size.width * 0.48f, size.height * 0.48f), size.minDimension * 0.16f)
            }

            SceneType.BEDTIME_STAR_COUNTING, SceneType.STAR_CASTLE -> {
                drawSkyGradient(Color(0xFF261E54), Color(0xFF5E4EA5))
                drawSparkleStars(count = 18, tint = SunnyYellow)
                drawCrescentMoon(Offset(size.width * 0.18f, size.height * 0.22f), size.minDimension * 0.12f)
                drawCastleSilhouette(Offset(size.width * 0.72f, size.height * 0.74f), size.minDimension * 0.34f)
                drawFluffyCloud(Offset(size.width * 0.32f, size.height * 0.78f), size.width * 0.28f, Color(0xFFECE8FF))
                drawMascotFace(mascot, Offset(size.width * 0.32f, size.height * 0.58f), size.minDimension * 0.15f)
            }

            SceneType.BEDTIME_SWEET_DREAMS -> {
                drawSkyGradient(Color(0xFF342A6E), Color(0xFF6B58B8))
                drawSparkleStars(count = 12, tint = StarGold)
                // Cozy cream blanket wave
                drawRoundRect(
                    color = CoralPink,
                    topLeft = Offset(size.width * 0.12f, size.height * 0.62f),
                    size = Size(size.width * 0.76f, size.height * 0.34f),
                    cornerRadius = CornerRadius(40f, 40f)
                )
                drawRoundRect(
                    color = PureWhite,
                    topLeft = Offset(size.width * 0.18f, size.height * 0.54f),
                    size = Size(size.width * 0.64f, size.height * 0.18f),
                    cornerRadius = CornerRadius(28f, 28f)
                )
                drawMascotFace(mascot, Offset(size.width * 0.5f, size.height * 0.52f), size.minDimension * 0.16f)
            }

            // Story 3: Forest Turtle
            SceneType.FOREST_MORNING, SceneType.MAGIC_FOREST -> {
                drawSkyGradient(Color(0xFF9BE3C1), Color(0xFFEAFBF2))
                drawSun(Offset(size.width * 0.2f, size.height * 0.2f), size.minDimension * 0.12f)
                drawRollingHills(Color(0xFF64C78D), Color(0xFF3F9E6B))
                drawStoryTree(Offset(size.width * 0.18f, size.height * 0.68f), size.minDimension * 0.3f)
                drawStoryTree(Offset(size.width * 0.84f, size.height * 0.66f), size.minDimension * 0.32f)
                drawFlowerDots()
                drawMascotFace(mascot, Offset(size.width * 0.5f, size.height * 0.66f), size.minDimension * 0.16f)
            }

            SceneType.FOREST_RIVER_STONES -> {
                drawSkyGradient(Color(0xFF8CD6FA), Color(0xFFE2F7EE))
                drawRollingHills(Color(0xFF66C98C), Color(0xFF4CAF7C))
                // Sparkling blue river band
                val river = Path().apply {
                    moveTo(0f, size.height * 0.72f)
                    quadraticTo(size.width * 0.5f, size.height * 0.58f, size.width, size.height * 0.75f)
                    lineTo(size.width, size.height)
                    lineTo(0f, size.height)
                    close()
                }
                drawPath(river, color = SkyBlue)
                // Stepping stones
                drawOval(Color(0xFFBDC7D1), Offset(size.width * 0.26f, size.height * 0.78f), Size(size.width * 0.14f, size.height * 0.08f))
                drawOval(Color(0xFFAAB6C2), Offset(size.width * 0.48f, size.height * 0.74f), Size(size.width * 0.15f, size.height * 0.09f))
                drawOval(Color(0xFFBDC7D1), Offset(size.width * 0.7f, size.height * 0.8f), Size(size.width * 0.14f, size.height * 0.08f))
                drawMascotFace(mascot, Offset(size.width * 0.28f, size.height * 0.56f), size.minDimension * 0.15f)
            }

            SceneType.FOREST_HELPING_FRIENDS -> {
                drawSkyGradient(Color(0xFF9AD9FF), Color(0xFFE8FBF0))
                drawRollingHills(Color(0xFF5DC486), Color(0xFF3E9C67))
                drawRect(SkyBlue, Offset(0f, size.height * 0.76f), Size(size.width, size.height * 0.24f))
                // Wooden log bridge
                drawRoundRect(
                    color = Color(0xFFA06436),
                    topLeft = Offset(size.width * 0.15f, size.height * 0.68f),
                    size = Size(size.width * 0.7f, size.height * 0.12f),
                    cornerRadius = CornerRadius(24f, 24f)
                )
                drawMascotFace(mascot, Offset(size.width * 0.36f, size.height * 0.52f), size.minDimension * 0.13f)
                drawMascotFace(MascotType.RABBIT, Offset(size.width * 0.66f, size.height * 0.52f), size.minDimension * 0.13f)
            }

            SceneType.FOREST_PICNIC_CELEBRATION -> {
                drawSkyGradient(Color(0xFFFFE09E), Color(0xFFFFF8E5))
                drawRollingHills(Color(0xFF69CC8D), Color(0xFF4CAF7C))
                drawStoryTree(Offset(size.width * 0.8f, size.height * 0.64f), size.minDimension * 0.32f)
                drawSparkleStars(count = 7, tint = WarmOrange)
                // Picnic blanket
                drawRoundRect(
                    color = CoralPink,
                    topLeft = Offset(size.width * 0.2f, size.height * 0.76f),
                    size = Size(size.width * 0.56f, size.height * 0.16f),
                    cornerRadius = CornerRadius(20f, 20f)
                )
                drawMascotFace(mascot, Offset(size.width * 0.48f, size.height * 0.62f), size.minDimension * 0.16f)
            }

            // Story 4: Golden Lantern of Honesty
            SceneType.LANTERN_MARKET, SceneType.LANTERN_FESTIVAL_GLOW -> {
                drawSkyGradient(Color(0xFF3C2F70), Color(0xFF7D57A8))
                drawSparkleStars(count = 10, tint = SunnyYellow)
                // Hanging glowing golden lanterns
                drawGlowingLantern(Offset(size.width * 0.2f, size.height * 0.32f), size.minDimension * 0.1f)
                drawGlowingLantern(Offset(size.width * 0.5f, size.height * 0.25f), size.minDimension * 0.12f)
                drawGlowingLantern(Offset(size.width * 0.8f, size.height * 0.34f), size.minDimension * 0.1f)
                drawRollingHills(Color(0xFF4B3D80), Color(0xFF2B2252))
                drawMascotFace(mascot, Offset(size.width * 0.5f, size.height * 0.68f), size.minDimension * 0.16f)
            }

            SceneType.LANTERN_LOST_POUCH, SceneType.LANTERN_WISE_SEARCH, SceneType.LANTERN_HONEST_RETURN -> {
                drawSkyGradient(Color(0xFFFFD685), Color(0xFFFFF5DC))
                drawSun(Offset(size.width * 0.82f, size.height * 0.22f), size.minDimension * 0.12f)
                drawCozyHouse(Offset(size.width * 0.22f, size.height * 0.64f), size.minDimension * 0.24f)
                drawGlowingLantern(Offset(size.width * 0.66f, size.height * 0.64f), size.minDimension * 0.12f)
                drawMascotFace(mascot, Offset(size.width * 0.45f, size.height * 0.66f), size.minDimension * 0.16f)
            }

            // Story 5: Mimi on Rainbow Island
            SceneType.ISLAND_BOAT, SceneType.OCEAN_REEF -> {
                drawSkyGradient(Color(0xFF7DC7FF), Color(0xFFE0F7FF))
                drawSun(Offset(size.width * 0.18f, size.height * 0.22f), size.minDimension * 0.12f)
                drawFluffyCloud(Offset(size.width * 0.72f, size.height * 0.24f), size.width * 0.22f)
                // Sparkling turquoise sea
                drawRect(
                    brush = Brush.verticalGradient(listOf(Color(0xFF4FB3F6), Color(0xFF2D85D0))),
                    topLeft = Offset(0f, size.height * 0.62f),
                    size = Size(size.width, size.height * 0.38f)
                )
                // Pink sailboat hull
                val boat = Path().apply {
                    moveTo(size.width * 0.3f, size.height * 0.68f)
                    lineTo(size.width * 0.7f, size.height * 0.68f)
                    lineTo(size.width * 0.62f, size.height * 0.82f)
                    lineTo(size.width * 0.38f, size.height * 0.82f)
                    close()
                }
                drawPath(boat, color = CoralPink)
                drawMascotFace(mascot, Offset(size.width * 0.5f, size.height * 0.55f), size.minDimension * 0.15f)
            }

            SceneType.ISLAND_COLOR_FLOWERS, SceneType.ISLAND_RAINBOW_PARTY -> {
                drawSkyGradient(Color(0xFFFFD8EC), Color(0xFFFFF8E8))
                drawRainbowArc(Offset(size.width * 0.5f, size.height * 0.86f), size.width * 0.44f)
                drawRollingHills(Color(0xFF7CE09D), Color(0xFF4CAF7C))
                drawFlowerDots()
                drawMascotFace(mascot, Offset(size.width * 0.5f, size.height * 0.66f), size.minDimension * 0.16f)
            }

            SceneType.ISLAND_WATERFALL -> {
                drawSkyGradient(Color(0xFF8CD5FF), Color(0xFFEBFBFF))
                drawRollingHills(Color(0xFF5DC486), Color(0xFF3E9C67))
                // Waterfall column
                drawRoundRect(
                    brush = Brush.verticalGradient(listOf(Color(0xFFB3E8FF), Color(0xFF5A9BF6))),
                    topLeft = Offset(size.width * 0.62f, size.height * 0.24f),
                    size = Size(size.width * 0.18f, size.height * 0.76f),
                    cornerRadius = CornerRadius(24f, 24f)
                )
                // Splash bubbles
                drawCircle(PureWhite.copy(alpha = 0.8f), size.minDimension * 0.05f, Offset(size.width * 0.64f, size.height * 0.84f))
                drawCircle(PureWhite.copy(alpha = 0.8f), size.minDimension * 0.06f, Offset(size.width * 0.76f, size.height * 0.86f))
                drawMascotFace(mascot, Offset(size.width * 0.34f, size.height * 0.64f), size.minDimension * 0.16f)
            }

            // Story 6: Stargazer & Magic Compass
            SceneType.DESERT_TENT, SceneType.DESERT_DUNES_JOURNEY -> {
                drawSkyGradient(Color(0xFF2D2759), Color(0xFF6B4E9B))
                drawCrescentMoon(Offset(size.width * 0.82f, size.height * 0.22f), size.minDimension * 0.12f)
                drawSparkleStars(count = 14, tint = StarGold)
                drawDesertDunes()
                // Warm tent
                val tent = Path().apply {
                    moveTo(size.width * 0.12f, size.height * 0.78f)
                    lineTo(size.width * 0.28f, size.height * 0.48f)
                    lineTo(size.width * 0.44f, size.height * 0.78f)
                    close()
                }
                drawPath(tent, color = CoralPink)
                drawMascotFace(mascot, Offset(size.width * 0.64f, size.height * 0.66f), size.minDimension * 0.15f)
            }

            SceneType.DESERT_COMPASS_GLOW -> {
                drawSkyGradient(Color(0xFF282252), Color(0xFF5E4EA5))
                drawSparkleStars(count = 12, tint = SunnyYellow)
                drawDesertDunes()
                // Glowing golden compass
                val compassCenter = Offset(size.width * 0.34f, size.height * 0.56f)
                val cr = size.minDimension * 0.18f
                drawCircle(SunnyYellow.copy(alpha = 0.25f), cr * 1.4f, compassCenter)
                drawCircle(SunnyYellow, cr, compassCenter)
                drawCircle(Color(0xFFFFF8E1), cr * 0.82f, compassCenter)
                drawLine(CoralPink, Offset(compassCenter.x, compassCenter.y - cr * 0.6f), Offset(compassCenter.x, compassCenter.y + cr * 0.6f), strokeWidth = 8f, cap = StrokeCap.Round)
                drawMascotFace(mascot, Offset(size.width * 0.68f, size.height * 0.64f), size.minDimension * 0.15f)
            }

            SceneType.DESERT_OBSERVATORY, SceneType.DESERT_CONSTELLATIONS -> {
                drawSkyGradient(Color(0xFF1F1A47), Color(0xFF4D3E8E))
                drawSparkleStars(count = 16, tint = StarGold)
                val c1 = Offset(size.width * 0.2f, size.height * 0.24f)
                val c2 = Offset(size.width * 0.35f, size.height * 0.18f)
                val c3 = Offset(size.width * 0.48f, size.height * 0.3f)
                val c4 = Offset(size.width * 0.64f, size.height * 0.2f)
                drawLine(SunnyYellow.copy(alpha = 0.6f), c1, c2, 3f)
                drawLine(SunnyYellow.copy(alpha = 0.6f), c2, c3, 3f)
                drawLine(SunnyYellow.copy(alpha = 0.6f), c3, c4, 3f)
                listOf(c1, c2, c3, c4).forEach { drawCircle(SunnyYellow, 8f, it) }
                drawDesertDunes()
                drawCircle(Color(0xFFE8E2F8), size.minDimension * 0.18f, Offset(size.width * 0.26f, size.height * 0.72f))
                drawMascotFace(mascot, Offset(size.width * 0.62f, size.height * 0.65f), size.minDimension * 0.15f)
            }

            else -> drawSpaceSeaOrMysteryScene(sceneType, mascot)
        }
    }
}

private fun DrawScope.drawSkyGradient(top: Color, bottom: Color) {
    drawRect(brush = Brush.verticalGradient(listOf(top, bottom)))
}

private fun DrawScope.drawSun(center: Offset, radius: Float, color: Color = SunnyYellow) {
    drawCircle(color = color.copy(alpha = 0.25f), radius = radius * 1.45f, center = center)
    drawCircle(color = color, radius = radius, center = center)
}

private fun DrawScope.drawCrescentMoon(center: Offset, radius: Float) {
    drawCircle(color = SunnyYellow.copy(alpha = 0.22f), radius = radius * 1.4f, center = center)
    drawCircle(color = SunnyYellow, radius = radius, center = center)
    drawCircle(
        color = Color(0xFF342A6E),
        radius = radius * 0.85f,
        center = Offset(center.x + radius * 0.38f, center.y - radius * 0.14f)
    )
}

private fun DrawScope.drawFluffyCloud(center: Offset, width: Float, color: Color = PureWhite) {
    val r = width * 0.24f
    drawCircle(color, r, Offset(center.x - r * 1.1f, center.y + r * 0.1f))
    drawCircle(color, r * 1.25f, Offset(center.x, center.y - r * 0.15f))
    drawCircle(color, r * 0.95f, Offset(center.x + r * 1.15f, center.y + r * 0.12f))
    drawRoundRect(
        color = color,
        topLeft = Offset(center.x - r * 1.8f, center.y + r * 0.05f),
        size = Size(r * 3.6f, r * 1.05f),
        cornerRadius = CornerRadius(r, r)
    )
}

private fun DrawScope.drawRollingHills(backColor: Color, frontColor: Color) {
    val backHill = Path().apply {
        moveTo(0f, size.height * 0.72f)
        quadraticTo(size.width * 0.3f, size.height * 0.54f, size.width * 0.65f, size.height * 0.7f)
        quadraticTo(size.width * 0.86f, size.height * 0.78f, size.width, size.height * 0.64f)
        lineTo(size.width, size.height)
        lineTo(0f, size.height)
        close()
    }
    val frontHill = Path().apply {
        moveTo(0f, size.height * 0.8f)
        quadraticTo(size.width * 0.45f, size.height * 0.66f, size.width, size.height * 0.82f)
        lineTo(size.width, size.height)
        lineTo(0f, size.height)
        close()
    }
    drawPath(backHill, color = backColor)
    drawPath(frontHill, color = frontColor)
}

private fun DrawScope.drawDesertDunes() {
    val dune1 = Path().apply {
        moveTo(0f, size.height * 0.74f)
        quadraticTo(size.width * 0.32f, size.height * 0.58f, size.width * 0.7f, size.height * 0.75f)
        lineTo(size.width, size.height * 0.68f)
        lineTo(size.width, size.height)
        lineTo(0f, size.height)
        close()
    }
    val dune2 = Path().apply {
        moveTo(0f, size.height * 0.84f)
        quadraticTo(size.width * 0.55f, size.height * 0.68f, size.width, size.height * 0.82f)
        lineTo(size.width, size.height)
        lineTo(0f, size.height)
        close()
    }
    drawPath(dune1, color = WarmOrange)
    drawPath(dune2, color = Color(0xFFD97D24))
}

private fun DrawScope.drawHotAirBalloon(center: Offset, radius: Float) {
    // Ropes
    drawLine(Color(0xFF7A5636), Offset(center.x - radius * 0.45f, center.y + radius * 0.75f), Offset(center.x - radius * 0.25f, center.y + radius * 1.25f), 4f)
    drawLine(Color(0xFF7A5636), Offset(center.x + radius * 0.45f, center.y + radius * 0.75f), Offset(center.x + radius * 0.25f, center.y + radius * 1.25f), 4f)
    // Basket
    drawRoundRect(
        color = Color(0xFFA86F3E),
        topLeft = Offset(center.x - radius * 0.36f, center.y + radius * 1.18f),
        size = Size(radius * 0.72f, radius * 0.48f),
        cornerRadius = CornerRadius(12f, 12f)
    )
    // Balloon dome with bright stripes
    drawCircle(color = CoralPink, radius = radius, center = center)
    drawOval(
        color = SunnyYellow,
        topLeft = Offset(center.x - radius * 0.6f, center.y - radius),
        size = Size(radius * 1.2f, radius * 2f)
    )
    drawOval(
        color = SkyBlue,
        topLeft = Offset(center.x - radius * 0.24f, center.y - radius),
        size = Size(radius * 0.48f, radius * 2f)
    )
}

private fun DrawScope.drawRainbowArc(center: Offset, maxRadius: Float) {
    val colors = listOf(CoralPink, WarmOrange, SunnyYellow, FreshGreen, SkyBlue, DeepPurple)
    val strokeW = maxRadius * 0.085f
    colors.forEachIndexed { idx, color ->
        val r = maxRadius - idx * strokeW
        if (r > 0f) {
            drawArc(
                color = color.copy(alpha = 0.85f),
                startAngle = 180f,
                sweepAngle = 180f,
                useCenter = false,
                topLeft = Offset(center.x - r, center.y - r),
                size = Size(r * 2f, r * 2f),
                style = Stroke(width = strokeW, cap = StrokeCap.Round)
            )
        }
    }
}

private fun DrawScope.drawStoryTree(baseCenter: Offset, height: Float) {
    drawRoundRect(
        color = Color(0xFF8C5A34),
        topLeft = Offset(baseCenter.x - height * 0.1f, baseCenter.y - height * 0.35f),
        size = Size(height * 0.2f, height * 0.55f),
        cornerRadius = CornerRadius(10f, 10f)
    )
    drawCircle(Color(0xFF399361), height * 0.34f, Offset(baseCenter.x, baseCenter.y - height * 0.58f))
    drawCircle(FreshGreen, height * 0.26f, Offset(baseCenter.x - height * 0.22f, baseCenter.y - height * 0.44f))
    drawCircle(FreshGreen, height * 0.26f, Offset(baseCenter.x + height * 0.22f, baseCenter.y - height * 0.44f))
}

private fun DrawScope.drawCozyHouse(baseCenter: Offset, sizeUnit: Float) {
    drawRoundRect(
        color = Color(0xFFFFF4DF),
        topLeft = Offset(baseCenter.x - sizeUnit * 0.55f, baseCenter.y - sizeUnit * 0.45f),
        size = Size(sizeUnit * 1.1f, sizeUnit * 0.85f),
        cornerRadius = CornerRadius(14f, 14f)
    )
    val roof = Path().apply {
        moveTo(baseCenter.x - sizeUnit * 0.68f, baseCenter.y - sizeUnit * 0.4f)
        lineTo(baseCenter.x, baseCenter.y - sizeUnit * 1.0f)
        lineTo(baseCenter.x + sizeUnit * 0.68f, baseCenter.y - sizeUnit * 0.4f)
        close()
    }
    drawPath(roof, color = CoralPink)
    drawRoundRect(
        color = SunnyYellow,
        topLeft = Offset(baseCenter.x - sizeUnit * 0.18f, baseCenter.y - sizeUnit * 0.16f),
        size = Size(sizeUnit * 0.36f, sizeUnit * 0.36f),
        cornerRadius = CornerRadius(8f, 8f)
    )
}

private fun DrawScope.drawGlowingLantern(center: Offset, radius: Float) {
    drawLine(SunnyYellow.copy(alpha = 0.7f), Offset(center.x, 0f), Offset(center.x, center.y - radius), 3f)
    drawCircle(SunnyYellow.copy(alpha = 0.25f), radius * 1.65f, center)
    drawRoundRect(
        color = WarmOrange,
        topLeft = Offset(center.x - radius * 0.75f, center.y - radius),
        size = Size(radius * 1.5f, radius * 2f),
        cornerRadius = CornerRadius(radius * 0.6f, radius * 0.6f)
    )
    drawCircle(Color(0xFFFFF7C2), radius * 0.45f, center)
}

private fun DrawScope.drawCastleSilhouette(baseCenter: Offset, scale: Float) {
    val castleColor = Color(0xFF42347A)
    drawRoundRect(
        color = castleColor,
        topLeft = Offset(baseCenter.x - scale * 0.45f, baseCenter.y - scale * 0.55f),
        size = Size(scale * 0.9f, scale * 0.85f),
        cornerRadius = CornerRadius(12f, 12f)
    )
    val spire = Path().apply {
        moveTo(baseCenter.x - scale * 0.22f, baseCenter.y - scale * 0.55f)
        lineTo(baseCenter.x, baseCenter.y - scale * 1.05f)
        lineTo(baseCenter.x + scale * 0.22f, baseCenter.y - scale * 0.55f)
        close()
    }
    drawPath(spire, color = CoralPink)
    drawCircle(SunnyYellow, scale * 0.1f, Offset(baseCenter.x, baseCenter.y - scale * 0.25f))
}

private fun DrawScope.drawFlowerDots() {
    val dots = listOf(
        Triple(0.14f, 0.85f, CoralPink),
        Triple(0.24f, 0.9f, SunnyYellow),
        Triple(0.42f, 0.88f, PureWhite),
        Triple(0.66f, 0.87f, CoralPink),
        Triple(0.79f, 0.91f, SunnyYellow),
        Triple(0.88f, 0.84f, PureWhite)
    )
    dots.forEach { (xf, yf, col) ->
        drawCircle(col, size.minDimension * 0.024f, Offset(size.width * xf, size.height * yf))
    }
}

private fun DrawScope.drawSparkleStars(count: Int, tint: Color) {
    for (i in 0 until count) {
        val x = ((i * 73 + 19) % 92 + 4) / 100f * size.width
        val y = ((i * 41 + 11) % 48 + 7) / 100f * size.height
        val r = if (i % 3 == 0) 8f else 4.5f
        drawFourPointStar(Offset(x, y), r, tint.copy(alpha = if (i % 2 == 0) 0.95f else 0.65f))
    }
}

private fun DrawScope.drawFourPointStar(center: Offset, radius: Float, color: Color) {
    val path = Path()
    for (i in 0 until 8) {
        val angle = i * Math.PI / 4.0
        val dist = if (i % 2 == 0) radius else radius * 0.35f
        val px = center.x + (cos(angle) * dist).toFloat()
        val py = center.y + (sin(angle) * dist).toFloat()
        if (i == 0) path.moveTo(px, py) else path.lineTo(px, py)
    }
    path.close()
    drawPath(path, color = color)
}
