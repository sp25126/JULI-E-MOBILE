package com.juliassistant.juliE.core.ui.component

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarData
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.juliassistant.juliE.core.ui.designsystem.JuliESpacing
import com.juliassistant.juliE.core.ui.designsystem.SuccessGreenLight
import com.juliassistant.juliE.core.ui.designsystem.WarningAmberLight

sealed class JuliSnackbarType {
    object Success : JuliSnackbarType()
    object Error : JuliSnackbarType()
    object Info : JuliSnackbarType()
    object Warning : JuliSnackbarType()
}

suspend fun SnackbarHostState.showJuliSnackbar(
    message: String,
    type: JuliSnackbarType = JuliSnackbarType.Info,
    actionLabel: String? = null
) {
    // We pass the type as part of the actionLabel for parsing in the Host, 
    // or we can use custom visuals entirely. Here we use basic Snackbar for simplicity 
    // but styled differently via Host if needed. For true custom snacking, we build CustomSnackbar.
    val result = showSnackbar(
        message = message,
        actionLabel = actionLabel,
        duration = SnackbarDuration.Short
    )
}

@Composable
fun JuliSnackbarHost(hostState: SnackbarHostState) {
    SnackbarHost(hostState = hostState) { data ->
        // Note: For full support of JuliSnackbarType via state, we'd normally pass 
        // a custom object. Since standard SnackbarData only takes String, 
        // we'll apply a default Info style here, or parse message text if needed.
        // For this step, we'll build the generic visual matching the Info/Primary container spec.
        
        Snackbar(
            shape = RoundedCornerShape(8.dp),
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
            action = {
                data.visuals.actionLabel?.let { label ->
                    TextButton(onClick = { data.performAction() }) {
                        Text(text = label, color = MaterialTheme.colorScheme.primary)
                    }
                }
            }
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(vertical = JuliESpacing.xs)
            ) {
                Icon(
                    imageVector = Icons.Filled.Info, // Defaulting to info icon for standard calls
                    contentDescription = null,
                    modifier = Modifier.size(20.dp),
                    tint = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Spacer(modifier = Modifier.width(JuliESpacing.sm))
                Text(
                    text = data.visuals.message,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}
