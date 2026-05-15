package `in`.shale.nammapride.feature.stars

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import `in`.shale.nammapride.core.ui.ScreenPadding
import `in`.shale.nammapride.core.ui.SectionCard

@Composable
fun StarsScreen(viewModel: StarsViewModel = hiltViewModel()) {
    val achievements by viewModel.achievements.collectAsState()
    LaunchedEffect(Unit) { viewModel.refresh() }
    LazyColumn(contentPadding = ScreenPadding, verticalArrangement = Arrangement.spacedBy(12.dp)) {
        if (achievements.isEmpty()) item { SectionCard("Student stars") { Text("No achievements cached yet") } }
        items(achievements, key = { it.id }) { star ->
            SectionCard(star.title) {
                AsyncImage(
                    model = star.imageUrl,
                    contentDescription = star.studentName,
                    modifier = Modifier.height(180.dp)
                )
                Text(star.studentName)
                Text(star.description)
                AssistChip(onClick = {}, label = { Text(star.category.name) })
            }
        }
    }
}
