package com.example.dvtandroidassessment.core.presentation.components

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.dvtandroidassessment.ui.theme.PreviewTheme
import com.example.dvtandroidassessment.ui.theme.ThemePreviews

@Composable
fun PrimaryAlertDialog(
    modifier: Modifier = Modifier,
    text: String,
    confirmButtonText: String,
    onConfirmButtonClicked: () -> Unit,
    onDismissRequest: () -> Unit
) {
    AlertDialog(
        modifier = modifier,
        text = {
            Text(text = text)
        },
        onDismissRequest = onDismissRequest,
        confirmButton = {
            PrimaryTextButton(
                text = confirmButtonText,
                onClick = onConfirmButtonClicked
            )
        }
    )
}

@ThemePreviews
@Composable
private fun PrimaryAlertDialogPreview() {
    PreviewTheme {
        PrimaryAlertDialog(
            text = "This is a primary alert dialog",
            confirmButtonText = "Confirm",
            onConfirmButtonClicked = {},
            onDismissRequest = {}
        )
    }
}