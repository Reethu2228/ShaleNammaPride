package `in`.shale.nammapride.core.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import `in`.shale.nammapride.core.model.Language

@Composable
fun LanguageToggle(viewModel: LanguageViewModel = hiltViewModel()) {
    val language by viewModel.language.collectAsState()
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        FilterChip(
            selected = language == Language.English,
            onClick = { viewModel.choose(Language.English) },
            label = { Text("English") }
        )
        FilterChip(
            selected = language == Language.Kannada,
            onClick = { viewModel.choose(Language.Kannada) },
            label = { Text("ಕನ್ನಡ") }
        )
    }
}
