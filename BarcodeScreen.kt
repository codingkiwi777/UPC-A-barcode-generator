package com.example.upc_barcode

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp

@Composable
fun BarcodeScreen(modifier: Modifier = Modifier) {
    var textInput by remember { mutableStateOf(TextFieldValue("")) }
    var codeToDisplay by remember { mutableStateOf("") }
    var validationMessage by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Spacer(modifier = Modifier.height(32.dp))

        OutlinedTextField(
            value = textInput,
            onValueChange = { newValue ->
                // allow only numbers and max 12 digits
                if (newValue.text.all { it.isDigit() } && newValue.text.length <= 12) {
                    textInput = newValue
                    validationMessage = ""
                }
            },
            label = { Text("Zadejte 12-místný kód") },
            placeholder = { Text("123456789012") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        // button for drawing the barcode
        Button(
            onClick = {
                // does the code have exactly 12 digits?
                if (textInput.text.length == 12) {
                    val code = textInput.text

                    // validate the check digit
                    if (UPCAValidator.isValidUPCA(code)) {
                        codeToDisplay = code
                        validationMessage = "✓ Kód je platný"
                    } else {
                        codeToDisplay = ""
                        val correctCheckDigit = UPCAValidator.calculateCheckDigit(code)
                        validationMessage = "✗ Neplatný kód! Správná kontrolní číslice by měla být: $correctCheckDigit"
                    }
                } else {
                    validationMessage = "✗ Kód musí mít přesně 12 číslic"
                    codeToDisplay = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Vykreslit čárový kód")
        }

        // displaying the validation message
        if (validationMessage.isNotEmpty()) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = validationMessage,
                color = if (validationMessage.startsWith("✓")) Color.Green else Color.Red,
                modifier = Modifier.padding(8.dp)
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        // displaying the barcode
        if (codeToDisplay.isNotEmpty()) {
            BarcodeCanvas(
                code = codeToDisplay,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .padding(16.dp)
            )
        }
    }
}
