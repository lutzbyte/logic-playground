package com.logicplayground.app.ui.components

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathBuilder
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp
import kotlin.math.cos
import kotlin.math.sin

private fun buildIcon(name: String, block: ImageVector.Builder.() -> Unit): ImageVector =
    ImageVector.Builder(
        name = name,
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
    ).apply(block).build()

private fun ImageVector.Builder.outline(block: PathBuilder.() -> Unit) {
    path(
        stroke = SolidColor(Color.Black),
        strokeLineWidth = 2f,
        strokeLineCap = StrokeCap.Round,
        strokeLineJoin = StrokeJoin.Round,
        pathBuilder = block,
    )
}

private fun ImageVector.Builder.solid(block: PathBuilder.() -> Unit) {
    path(
        fill = SolidColor(Color.Black),
        pathBuilder = block,
    )
}

private fun PathBuilder.line(x1: Float, y1: Float, x2: Float, y2: Float) {
    moveTo(x1, y1)
    lineTo(x2, y2)
}

private fun PathBuilder.circle(cx: Float, cy: Float, r: Float) {
    moveTo(cx + r, cy)
    arcTo(r, r, 0f, true, true, cx - r, cy)
    arcTo(r, r, 0f, true, true, cx + r, cy)
    close()
}

/** Ikon bergaya garis, digambar sendiri agar tidak perlu material-icons-extended. */
object LpIcons {

    val ArrowBack: ImageVector = buildIcon("ArrowBack") {
        outline {
            line(19f, 12f, 5f, 12f)
            moveTo(11f, 6f)
            lineTo(5f, 12f)
            lineTo(11f, 18f)
        }
    }

    val ArrowForward: ImageVector = buildIcon("ArrowForward") {
        outline {
            line(5f, 12f, 19f, 12f)
            moveTo(13f, 6f)
            lineTo(19f, 12f)
            lineTo(13f, 18f)
        }
    }

    val ChevronRight: ImageVector = buildIcon("ChevronRight") {
        outline {
            moveTo(9f, 6f)
            lineTo(15f, 12f)
            lineTo(9f, 18f)
        }
    }

    val Check: ImageVector = buildIcon("Check") {
        outline {
            moveTo(5f, 12.5f)
            lineTo(10f, 17.5f)
            lineTo(19f, 7f)
        }
    }

    val Close: ImageVector = buildIcon("Close") {
        outline {
            line(6f, 6f, 18f, 18f)
            line(18f, 6f, 6f, 18f)
        }
    }

    val Code: ImageVector = buildIcon("Code") {
        outline {
            moveTo(8f, 7f)
            lineTo(3f, 12f)
            lineTo(8f, 17f)
            moveTo(16f, 7f)
            lineTo(21f, 12f)
            lineTo(16f, 17f)
            line(14f, 5f, 10f, 19f)
        }
    }

    val Home: ImageVector = buildIcon("Home") {
        outline {
            moveTo(4f, 11f)
            lineTo(12f, 4f)
            lineTo(20f, 11f)
            moveTo(6f, 10f)
            lineTo(6f, 20f)
            lineTo(18f, 20f)
            lineTo(18f, 10f)
        }
    }

    val Book: ImageVector = buildIcon("Book") {
        outline {
            moveTo(3f, 5f)
            lineTo(12f, 7f)
            lineTo(21f, 5f)
            lineTo(21f, 18f)
            lineTo(12f, 20f)
            lineTo(3f, 18f)
            close()
            line(12f, 7f, 12f, 20f)
        }
    }

    val Frame: ImageVector = buildIcon("Frame") {
        outline {
            moveTo(4f, 4f)
            lineTo(20f, 4f)
            lineTo(20f, 20f)
            lineTo(4f, 20f)
            close()
            line(12f, 9f, 12f, 15f)
            line(9f, 12f, 15f, 12f)
        }
    }

    val BarChart: ImageVector = buildIcon("BarChart") {
        outline {
            line(6f, 20f, 6f, 12f)
            line(12f, 20f, 12f, 6f)
            line(18f, 20f, 18f, 14f)
        }
    }

    val Settings: ImageVector = buildIcon("Settings") {
        outline {
            circle(12f, 12f, 6f)
            circle(12f, 12f, 2.5f)
            for (i in 0 until 8) {
                val angle = i * 45.0 * Math.PI / 180.0
                val c = cos(angle).toFloat()
                val s = sin(angle).toFloat()
                line(12f + 6f * c, 12f + 6f * s, 12f + 9.5f * c, 12f + 9.5f * s)
            }
        }
    }

    val Bookmark: ImageVector = buildIcon("Bookmark") {
        outline {
            moveTo(7f, 4f)
            lineTo(17f, 4f)
            lineTo(17f, 20f)
            lineTo(12f, 16f)
            lineTo(7f, 20f)
            close()
        }
    }

    val BookmarkFilled: ImageVector = buildIcon("BookmarkFilled") {
        solid {
            moveTo(7f, 4f)
            lineTo(17f, 4f)
            lineTo(17f, 20f)
            lineTo(12f, 16f)
            lineTo(7f, 20f)
            close()
        }
    }

    val Lightbulb: ImageVector = buildIcon("Lightbulb") {
        outline {
            circle(12f, 10f, 5.5f)
            line(10f, 18f, 14f, 18f)
            line(10.5f, 21f, 13.5f, 21f)
        }
    }

    val Trophy: ImageVector = buildIcon("Trophy") {
        outline {
            moveTo(7f, 4f)
            lineTo(17f, 4f)
            lineTo(17f, 9f)
            arcTo(5f, 5f, 0f, false, true, 7f, 9f)
            close()
            line(12f, 14f, 12f, 18f)
            line(8f, 20f, 16f, 20f)
        }
    }

    val Lock: ImageVector = buildIcon("Lock") {
        outline {
            moveTo(7f, 11f)
            lineTo(17f, 11f)
            lineTo(17f, 20f)
            lineTo(7f, 20f)
            close()
            moveTo(9f, 11f)
            lineTo(9f, 8f)
            arcTo(3f, 3f, 0f, false, true, 15f, 8f)
            lineTo(15f, 11f)
        }
    }

    val FilePlus: ImageVector = buildIcon("FilePlus") {
        outline {
            moveTo(7f, 3f)
            lineTo(14f, 3f)
            lineTo(18f, 7f)
            lineTo(18f, 21f)
            lineTo(7f, 21f)
            close()
            line(12.5f, 12f, 12.5f, 17f)
            line(10f, 14.5f, 15f, 14.5f)
        }
    }
}