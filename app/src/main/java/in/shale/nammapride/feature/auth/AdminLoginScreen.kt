package `in`.shale.nammapride.feature.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import `in`.shale.nammapride.core.ui.ScreenPadding
import `in`.shale.nammapride.core.ui.SectionCard

@Composable
fun AdminLoginScreen() {
    var phone by remember { mutableStateOf("") }
    var otp by remember { mutableStateOf("") }
    LazyColumn(contentPadding = ScreenPadding, verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            SectionCard("Admin login") {
                OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text("Phone number") })
                Button(onClick = {}) { Text("Send OTP") }
                OutlinedTextField(value = otp, onValueChange = { otp = it }, label = { Text("OTP") })
                Button(onClick = {}) { Text("Verify") }
                Text("OTP wiring uses Firebase Phone Auth callbacks and adminProfiles approval before write access.")
            }
        }
    }
}
