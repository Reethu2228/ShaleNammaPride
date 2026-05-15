package `in`.shale.nammapride.feature.feedback

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import `in`.shale.nammapride.core.model.FeedbackCategory
import `in`.shale.nammapride.core.ui.ScreenPadding
import `in`.shale.nammapride.core.ui.SectionCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FeedbackScreen(viewModel: FeedbackViewModel = hiltViewModel()) {
    val form by viewModel.form.collectAsState()
    var expanded by remember { mutableStateOf(false) }

    LazyColumn(contentPadding = ScreenPadding, verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            SectionCard("Feedback") {
                ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = it }) {
                    OutlinedTextField(
                        value = form.category.name,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Category") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) },
                        modifier = Modifier.menuAnchor()
                    )
                    ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                        FeedbackCategory.entries.forEach {
                            DropdownMenuItem(
                                text = { Text(it.name) },
                                onClick = {
                                    viewModel.updateCategory(it)
                                    expanded = false
                                }
                            )
                        }
                    }
                }
                OutlinedTextField(
                    value = form.message,
                    onValueChange = viewModel::updateMessage,
                    label = { Text("Message") },
                    minLines = 4
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = form.anonymous, onCheckedChange = viewModel::updateAnonymous)
                    Text("Submit anonymously")
                }
                if (!form.anonymous) {
                    OutlinedTextField(value = form.name, onValueChange = viewModel::updateName, label = { Text("Name") })
                }
                Text("Anonymous feedback stores no phone number, email, IP, or user identifier.")
                Button(onClick = viewModel::submit) { Text("Send feedback") }
                form.status?.let { Text(it) }
            }
        }
    }
}
