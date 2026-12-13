package com.example.shoppingpreferences

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// A Compose screen has no XML layout: setContent { } is used instead of
// setContentView(R.layout...). It extends ComponentActivity, not AppCompatActivity.
class ProfileComposeActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                ShoppingPreferencesScreen()
            }
        }
    }
}

@Composable
fun ShoppingPreferencesScreen() {
    // mutableStateOf: when the value changes, Compose redraws the parts that use it.
    // rememberSaveable: keeps the value between redraws and also after
    // screen rotation (plain remember would lose it on rotation).
    // "by" lets us write fullName instead of fullName.value.
    var fullName by rememberSaveable {
        mutableStateOf("")
    }
    var email by rememberSaveable {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            // Keeps the content out from under the status and navigation bars.
            .safeDrawingPadding()
            .padding(16.dp)
    ) {
        Text("Գնումների նախընտրություններ")

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        // A TextField does not keep the typed text by itself: it shows "value",
        // and onValueChange must write the new text ("it") back into the state.
        TextField(
            value = fullName,
            onValueChange = {
                fullName = it
            },
            label = {
                Text("Գնորդի անուն և ազգանուն")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        TextField(
            value = email,
            onValueChange = {
                email = it
            },
            label = {
                Text("Էլ․ փոստ")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        Button(
            // The lab asks to leave the click without any action for now.
            onClick = { },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("ՊԱՀՊԱՆԵԼ")
        }

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        Text("Տվյալները դեռ չեն պահպանվել")
    }
}
