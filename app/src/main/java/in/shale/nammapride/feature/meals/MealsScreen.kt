package `in`.shale.nammapride.feature.meals

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import `in`.shale.nammapride.core.ui.ScreenPadding
import `in`.shale.nammapride.core.ui.SectionCard

@Composable
fun MealsScreen(viewModel: MealsViewModel = hiltViewModel()) {
    val meals by viewModel.meals.collectAsState()
    LaunchedEffect(Unit) { viewModel.refresh() }
    LazyColumn(contentPadding = ScreenPadding, verticalArrangement = Arrangement.spacedBy(12.dp)) {
        if (meals.isEmpty()) item { SectionCard("Meal updates") { Text("No meal updates cached yet") } }
        items(meals, key = { it.id }) { meal ->
            SectionCard(meal.date) {
                AsyncImage(model = meal.imageUrl, contentDescription = "Meal photo")
                Text(meal.menu)
            }
        }
    }
}
