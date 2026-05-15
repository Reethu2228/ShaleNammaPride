package `in`.shale.nammapride.core.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val ShaleColors = lightColorScheme(
    primary = Color(0xFF1565C0),
    secondary = Color(0xFF2E7D32),
    tertiary = Color(0xFFF9A825),
    background = Color(0xFFFFFBF0),
    surface = Color(0xFFFFFFFF),
    error = Color(0xFFC62828)
)

@Composable
fun ShaleTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ShaleColors,
        typography = MaterialTheme.typography,
        content = content
    )
}
