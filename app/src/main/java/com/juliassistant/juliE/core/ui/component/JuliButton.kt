package com.juliassistant.juliE.core.ui.component

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.juliassistant.juliE.core.ui.designsystem.JuliESpacing
import com.juliassistant.juliE.core.ui.designsystem.ButtonCornerRadius
import androidx.compose.foundation.shape.RoundedCornerShape

enum class ButtonVariant { Primary, Secondary, Outlined, Ghost }

@Composable
fun JuliButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    variant: ButtonVariant = ButtonVariant.Primary,
    enabled: Boolean = true,
    isLoading: Boolean = false,
    leadingIcon: ImageVector? = null
) {
    val cornerShape = RoundedCornerShape(ButtonCornerRadius)
    val buttonModifier = modifier.defaultMinSize(minHeight = 48.dp)
    
    val content: @Composable () -> Unit = {
        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.size(20.dp),
                color = MaterialTheme.colorScheme.onPrimary,
                strokeWidth = 2.dp
            )
        } else {
            if (leadingIcon != null) {
                Icon(
                    imageVector = leadingIcon,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(JuliESpacing.xs))
            }
            Text(text = text, style = MaterialTheme.typography.labelLarge)
        }
    }

    when (variant) {
        ButtonVariant.Primary -> {
            Button(
                onClick = if (isLoading) { {} } else onClick,
                modifier = buttonModifier,
                enabled = enabled && !isLoading,
                shape = cornerShape
            ) { content() }
        }
        ButtonVariant.Secondary -> {
            FilledTonalButton(
                onClick = if (isLoading) { {} } else onClick,
                modifier = buttonModifier,
                enabled = enabled && !isLoading,
                shape = cornerShape
            ) { content() }
        }
        ButtonVariant.Outlined -> {
            OutlinedButton(
                onClick = if (isLoading) { {} } else onClick,
                modifier = buttonModifier,
                enabled = enabled && !isLoading,
                shape = cornerShape
            ) { content() }
        }
        ButtonVariant.Ghost -> {
            TextButton(
                onClick = if (isLoading) { {} } else onClick,
                modifier = buttonModifier,
                enabled = enabled && !isLoading,
                shape = cornerShape
            ) { content() }
        }
    }
}
