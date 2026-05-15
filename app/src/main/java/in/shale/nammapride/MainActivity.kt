package `in`.shale.nammapride

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import dagger.hilt.android.AndroidEntryPoint
import `in`.shale.nammapride.core.ui.ShaleTheme
import `in`.shale.nammapride.core.ui.ShaleApp

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ShaleTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    ShaleApp()
                }
            }
        }
    }
}
