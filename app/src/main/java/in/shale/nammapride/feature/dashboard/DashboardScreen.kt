package `in`.shale.nammapride.feature.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import `in`.shale.nammapride.core.ui.LanguageToggle
import `in`.shale.nammapride.core.ui.ScreenPadding
import `in`.shale.nammapride.core.ui.SectionCard

@Composable
fun DashboardScreen(
    onOpenAdmin: () -> Unit,
    viewModel: DashboardViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    LaunchedEffect(Unit) { viewModel.refresh() }

    LazyColumn(
        contentPadding = ScreenPadding,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column {
                    Text("Shale - Namma Pride", style = MaterialTheme.typography.headlineSmall)
                    Text("ಶಾಲೆ - ನಮ್ಮ ಹೆಮ್ಮೆ", style = MaterialTheme.typography.titleMedium)
                }
                Button(onClick = onOpenAdmin) { Text("Admin") }
            }
            LanguageToggle()
        }
        item {
            SectionCard("Latest meal") {
                Text(state.latestMeal?.menu ?: "No meal update yet")
                Text(state.latestMeal?.date ?: "Updates will appear here after sync")
            }
        }
        item {
            SectionCard("Student stars") {
                if (state.stars.isEmpty()) Text("Achievements will appear here")
                state.stars.forEach { Text("${it.title}: ${it.studentName}") }
            }
        }
        item {
            SectionCard("Facilities") {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 2.dp)) {
                    listOf("Meals", "Gallery", "Stars").forEach { FilterChip(selected = false, onClick = {}, label = { Text(it) }) }
                }
                Text("${state.gallery.size} cached facility photos")
            }
        }
        item {
            SectionCard("Announcements") {
                Text("School updates, events, and community notices are ready for the next module.")
            }
        }
    }
}
