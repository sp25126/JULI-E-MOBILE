package com.juliassistant.juliE.core.ui.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.juliassistant.juliE.core.ui.designsystem.BottomSheetCornerRadius
import com.juliassistant.juliE.core.ui.designsystem.JuliESpacing

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JuliBottomSheet(
    isVisible: Boolean,
    onDismiss: () -> Unit,
    title: String? = null,
    skipPartiallyExpanded: Boolean = false,
    content: @Composable ColumnScope.() -> Unit
) {
    if (isVisible) {
        val sheetState = rememberModalBottomSheetState(
            skipPartiallyExpanded = skipPartiallyExpanded
        )

        ModalBottomSheet(
            onDismissRequest = onDismiss,
            sheetState = sheetState,
            shape = RoundedCornerShape(
                topStart = BottomSheetCornerRadius,
                topEnd = BottomSheetCornerRadius
            ),
            dragHandle = {
                BottomSheetDefaults.DragHandle(
                    width = 32.dp,
                    height = 4.dp,
                    color = MaterialTheme.colorScheme.outlineVariant
                )
            },
            windowInsets = WindowInsets.ime
        ) {
            Column(
                modifier = Modifier
                    .padding(horizontal = JuliESpacing.md)
                    .padding(bottom = JuliESpacing.xl)
                    .verticalScroll(rememberScrollState())
            ) {
                if (title != null) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.headlineSmall,
                        modifier = Modifier.padding(bottom = JuliESpacing.md)
                    )
                }
                content()
            }
        }
    }
}
