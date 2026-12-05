package com.example.ui.illustrations

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.data.MascotType
import com.example.ui.theme.CoralPink
import com.example.ui.theme.DeepNavy
import com.example.ui.theme.DeepPurple
import com.example.ui.theme.FreshGreen
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SunnyYellow
import com.example.ui.theme.WarmOrange

@Composable
fun MascotAvatar(
    mascot: MascotType,
    modifier: Modifier = Modifier,
    size: Dp = 64.dp,
    backgroundColor: Color = mascot.accent.primary
) {
    Canvas(
        modifier = modifier
            .size(size)
            .semantics { contentDescription = mascot.arabicName }
    ) {
        val r = this.size.minDimension / 2f
        val center = Offset(this.size.width / 2f, this.size.height / 2f)

        // Outer soft halo & vibrant circular badge
        drawCircle(color = backgroundColor, radius = r, center = center)
        drawCircle(
            color = PureWhite.copy(alpha = 0.22f),
            radius = r * 0.86f,
            center = Offset(center.x - r * 0.1f, center.y - r * 0.12f)
        )

        drawMascotFace(mascot = mascot, center = Offset(center.x, center.y + r * 0.08f), radius = r * 0.56f)
    }
}

fun DrawScope.drawMascotFace(
    mascot: MascotType,
    center: Offset,
    radius: Float
) {
    val cheekPink = Color(0xFFFF9EB5)
    when (mascot) {
        MascotType.RABBIT -> {
            // Long white ears with pink inner ears
            drawOval(
                color = PureWhite,
                topLeft = Offset(center.x - radius * 0.62f, center.y - radius * 1.55f),
                size = Size(radius * 0.45f, radius * 1.1f)
            )
            drawOval(
                color = cheekPink,
                topLeft = Offset(center.x - radius * 0.52f, center.y - radius * 1.4f),
                size = Size(radius * 0.25f, radius * 0.78f)
            )
            drawOval(
                color = PureWhite,
                topLeft = Offset(center.x + radius * 0.17f, center.y - radius * 1.55f),
                size = Size(radius * 0.45f, radius * 1.1f)
            )
            drawOval(
                color = cheekPink,
                topLeft = Offset(center.x + radius * 0.27f, center.y - radius * 1.4f),
                size = Size(radius * 0.25f, radius * 0.78f)
            )
            // Head
            drawCircle(color = PureWhite, radius = radius * 0.92f, center = center)
            drawCuteEyesAndCheeks(center, radius, cheekPink)
            // Pink nose
            drawOval(
                color = CoralPink,
                topLeft = Offset(center.x - radius * 0.14f, center.y + radius * 0.02f),
                size = Size(radius * 0.28f, radius * 0.19f)
            )
            drawSmile(center, radius)
        }

        MascotType.FOX -> {
            val foxOrange = Color(0xFFF58229)
            val foxCream = Color(0xFFFFF4E4)
            // Pointy ears
            val leftEar = Path().apply {
                moveTo(center.x - radius * 0.85f, center.y - radius * 0.25f)
                lineTo(center.x - radius * 0.75f, center.y - radius * 1.25f)
                lineTo(center.x - radius * 0.12f, center.y - radius * 0.72f)
                close()
            }
            val rightEar = Path().apply {
                moveTo(center.x + radius * 0.85f, center.y - radius * 0.25f)
                lineTo(center.x + radius * 0.75f, center.y - radius * 1.25f)
                lineTo(center.x + radius * 0.12f, center.y - radius * 0.72f)
                close()
            }
            drawPath(leftEar, color = foxOrange)
            drawPath(rightEar, color = foxOrange)
            // Face
            drawOval(
                color = foxOrange,
                topLeft = Offset(center.x - radius, center.y - radius * 0.85f),
                size = Size(radius * 2f, radius * 1.72f)
            )
            // Cream cheeks
            drawOval(
                color = foxCream,
                topLeft = Offset(center.x - radius * 0.88f, center.y + radius * 0.02f),
                size = Size(radius * 0.9f, radius * 0.72f)
            )
            drawOval(
                color = foxCream,
                topLeft = Offset(center.x - radius * 0.02f, center.y + radius * 0.02f),
                size = Size(radius * 0.9f, radius * 0.72f)
            )
            drawCuteEyesAndCheeks(center, radius, cheekPink)
            drawCircle(color = DeepNavy, radius = radius * 0.13f, center = Offset(center.x, center.y + radius * 0.18f))
            drawSmile(Offset(center.x, center.y + radius * 0.08f), radius * 0.85f)
        }

        MascotType.OWL -> {
            val owlBody = Color(0xFF8C7AE6)
            val owlLight = Color(0xFFF6F2FF)
            // Ear tufts
            val leftTuft = Path().apply {
                moveTo(center.x - radius * 0.75f, center.y - radius * 0.45f)
                lineTo(center.x - radius * 0.85f, center.y - radius * 1.15f)
                lineTo(center.x - radius * 0.28f, center.y - radius * 0.78f)
                close()
            }
            val rightTuft = Path().apply {
                moveTo(center.x + radius * 0.75f, center.y - radius * 0.45f)
                lineTo(center.x + radius * 0.85f, center.y - radius * 1.15f)
                lineTo(center.x + radius * 0.28f, center.y - radius * 0.78f)
                close()
            }
            drawPath(leftTuft, color = owlBody)
            drawPath(rightTuft, color = owlBody)
            // Round body/head
            drawCircle(color = owlBody, radius = radius * 0.95f, center = center)
            // Big white eye rings
            drawCircle(color = owlLight, radius = radius * 0.42f, center = Offset(center.x - radius * 0.35f, center.y - radius * 0.1f))
            drawCircle(color = owlLight, radius = radius * 0.42f, center = Offset(center.x + radius * 0.35f, center.y - radius * 0.1f))
            // Pupils
            drawCircle(color = DeepNavy, radius = radius * 0.18f, center = Offset(center.x - radius * 0.34f, center.y - radius * 0.1f))
            drawCircle(color = DeepNavy, radius = radius * 0.18f, center = Offset(center.x + radius * 0.34f, center.y - radius * 0.1f))
            drawCircle(color = PureWhite, radius = radius * 0.06f, center = Offset(center.x - radius * 0.39f, center.y - radius * 0.16f))
            drawCircle(color = PureWhite, radius = radius * 0.06f, center = Offset(center.x + radius * 0.29f, center.y - radius * 0.16f))
            // Golden beak
            val beak = Path().apply {
                moveTo(center.x - radius * 0.18f, center.y + radius * 0.08f)
                lineTo(center.x + radius * 0.18f, center.y + radius * 0.08f)
                lineTo(center.x, center.y + radius * 0.4f)
                close()
            }
            drawPath(beak, color = SunnyYellow)
        }

        MascotType.BEAR -> {
            val bearBrown = Color(0xFFD08C54)
            val bearSnout = Color(0xFFFFE6C8)
            // Round ears
            drawCircle(color = bearBrown, radius = radius * 0.36f, center = Offset(center.x - radius * 0.72f, center.y - radius * 0.72f))
            drawCircle(color = bearSnout, radius = radius * 0.2f, center = Offset(center.x - radius * 0.72f, center.y - radius * 0.72f))
            drawCircle(color = bearBrown, radius = radius * 0.36f, center = Offset(center.x + radius * 0.72f, center.y - radius * 0.72f))
            drawCircle(color = bearSnout, radius = radius * 0.2f, center = Offset(center.x + radius * 0.72f, center.y - radius * 0.72f))
            // Head
            drawCircle(color = bearBrown, radius = radius * 0.94f, center = center)
            // Snout
            drawOval(
                color = bearSnout,
                topLeft = Offset(center.x - radius * 0.42f, center.y - radius * 0.05f),
                size = Size(radius * 0.84f, radius * 0.65f)
            )
            drawCuteEyesAndCheeks(center, radius, cheekPink)
            drawOval(
                color = DeepNavy,
                topLeft = Offset(center.x - radius * 0.17f, center.y + radius * 0.03f),
                size = Size(radius * 0.34f, radius * 0.22f)
            )
            drawSmile(Offset(center.x, center.y + radius * 0.1f), radius * 0.85f)
        }

        MascotType.TURTLE -> {
            val turtleGreen = Color(0xFF7FD99B)
            val shellGreen = Color(0xFF2E8B57)
            // Cute shell curve behind head
            drawRoundRect(
                color = shellGreen,
                topLeft = Offset(center.x - radius * 0.95f, center.y + radius * 0.2f),
                size = Size(radius * 1.9f, radius * 0.75f),
                cornerRadius = CornerRadius(radius * 0.5f, radius * 0.5f)
            )
            // Round turtle head
            drawCircle(color = turtleGreen, radius = radius * 0.88f, center = Offset(center.x, center.y - radius * 0.08f))
            drawCuteEyesAndCheeks(Offset(center.x, center.y - radius * 0.08f), radius, cheekPink)
            drawSmile(Offset(center.x, center.y - radius * 0.04f), radius)
        }

        MascotType.CAT -> {
            val catCream = Color(0xFFFFF6EE)
            val catPeach = Color(0xFFFFC1A1)
            // Triangle cat ears
            val leftEar = Path().apply {
                moveTo(center.x - radius * 0.82f, center.y - radius * 0.22f)
                lineTo(center.x - radius * 0.74f, center.y - radius * 1.18f)
                lineTo(center.x - radius * 0.15f, center.y - radius * 0.75f)
                close()
            }
            val rightEar = Path().apply {
                moveTo(center.x + radius * 0.82f, center.y - radius * 0.22f)
                lineTo(center.x + radius * 0.74f, center.y - radius * 1.18f)
                lineTo(center.x + radius * 0.15f, center.y - radius * 0.75f)
                close()
            }
            drawPath(leftEar, color = catCream)
            drawPath(rightEar, color = catCream)
            // Head
            drawOval(
                color = catCream,
                topLeft = Offset(center.x - radius * 0.96f, center.y - radius * 0.84f),
                size = Size(radius * 1.92f, radius * 1.68f)
            )
            // Forehead tabby stripe
            drawRoundRect(
                color = catPeach,
                topLeft = Offset(center.x - radius * 0.1f, center.y - radius * 0.82f),
                size = Size(radius * 0.2f, radius * 0.36f),
                cornerRadius = CornerRadius(8f, 8f)
            )
            drawCuteEyesAndCheeks(center, radius, cheekPink)
            drawOval(
                color = CoralPink,
                topLeft = Offset(center.x - radius * 0.12f, center.y + radius * 0.05f),
                size = Size(radius * 0.24f, radius * 0.16f)
            )
            drawSmile(center, radius * 0.9f)
            // Whiskers
            val stroke = Stroke(width = radius * 0.07f, cap = StrokeCap.Round)
            drawLine(DeepNavy.copy(alpha = 0.55f), Offset(center.x - radius * 0.58f, center.y + radius * 0.15f), Offset(center.x - radius * 0.98f, center.y + radius * 0.08f), stroke.width)
            drawLine(DeepNavy.copy(alpha = 0.55f), Offset(center.x - radius * 0.58f, center.y + radius * 0.3f), Offset(center.x - radius * 0.95f, center.y + radius * 0.34f), stroke.width)
            drawLine(DeepNavy.copy(alpha = 0.55f), Offset(center.x + radius * 0.58f, center.y + radius * 0.15f), Offset(center.x + radius * 0.98f, center.y + radius * 0.08f), stroke.width)
            drawLine(DeepNavy.copy(alpha = 0.55f), Offset(center.x + radius * 0.58f, center.y + radius * 0.3f), Offset(center.x + radius * 0.95f, center.y + radius * 0.34f), stroke.width)
        }
    }
}

private fun DrawScope.drawCuteEyesAndCheeks(center: Offset, radius: Float, cheekColor: Color) {
    // Rosy cheeks
    drawCircle(
        color = cheekColor.copy(alpha = 0.65f),
        radius = radius * 0.19f,
        center = Offset(center.x - radius * 0.52f, center.y + radius * 0.14f)
    )
    drawCircle(
        color = cheekColor.copy(alpha = 0.65f),
        radius = radius * 0.19f,
        center = Offset(center.x + radius * 0.52f, center.y + radius * 0.14f)
    )
    // Sparkling eyes
    drawCircle(color = DeepNavy, radius = radius * 0.14f, center = Offset(center.x - radius * 0.34f, center.y - radius * 0.12f))
    drawCircle(color = DeepNavy, radius = radius * 0.14f, center = Offset(center.x + radius * 0.34f, center.y - radius * 0.12f))
    drawCircle(color = PureWhite, radius = radius * 0.05f, center = Offset(center.x - radius * 0.38f, center.y - radius * 0.17f))
    drawCircle(color = PureWhite, radius = radius * 0.05f, center = Offset(center.x + radius * 0.30f, center.y - radius * 0.17f))
}

private fun DrawScope.drawSmile(center: Offset, radius: Float) {
    val smilePath = Path().apply {
        moveTo(center.x - radius * 0.22f, center.y + radius * 0.28f)
        quadraticTo(center.x, center.y + radius * 0.48f, center.x + radius * 0.22f, center.y + radius * 0.28f)
    }
    drawPath(
        path = smilePath,
        color = DeepNavy,
        style = Stroke(width = radius * 0.09f, cap = StrokeCap.Round)
    )
}
