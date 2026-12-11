package com.kaer.starsu.ui.component.uninstalldialog

import androidx.compose.runtime.Composable
import com.kaer.starsu.ui.LocalUiMode
import com.kaer.starsu.ui.UiMode

@Composable
fun UninstallDialog(
    show: Boolean,
    onDismissRequest: () -> Unit
) {
    when (LocalUiMode.current) {
        UiMode.Miuix -> UninstallDialogMiuix(show, onDismissRequest)
        UiMode.Material -> UninstallDialogMaterial(show, onDismissRequest)
    }
}
