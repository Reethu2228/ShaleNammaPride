package `in`.shale.nammapride.feature.gallery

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
fun GalleryScreen(viewModel: GalleryViewModel = hiltViewModel()) {
    val gallery by viewModel.gallery.collectAsState()
    LaunchedEffect(Unit) { viewModel.refresh() }
    LazyColumn(contentPadding = ScreenPadding, verticalArrangement = Arrangement.spacedBy(12.dp)) {
        if (gallery.isEmpty()) item { SectionCard("Facility gallery") { Text("No facility photos cached yet") } }
        items(gallery, key = { it.id }) { item ->
            SectionCard(item.caption.ifBlank { item.category.name }) {
                AsyncImage(
                    model = item.imageUrl,
                    contentDescription = item.caption,
                    modifier = Modifier.height(220.dp)
                )
                AssistChip(onClick = {}, label = { Text(item.category.name) })
            }
        }
    }
}
