package com.juliassistant.juliE.core.ui.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.juliassistant.juliE.core.ui.designsystem.CardCornerRadius
import com.juliassistant.juliE.core.ui.designsystem.JuliESpacing

enum class CardVariant { Elevated, Filled, Outlined }

@Composable
fun JuliCard(
    modifier: Modifier = Modifier,
    variant: CardVariant = CardVariant.Elevated,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val shape = RoundedCornerShape(CardCornerRadius)
    val cardModifier = if (onClick != null) modifier.clickable { onClick() } else modifier
    val contentModifier = Modifier.padding(JuliESpacing.md)

    when (variant) {
        CardVariant.Elevated -> {
            ElevatedCard(
                modifier = cardModifier,
                shape = shape,
                elevation = CardDefaults.elevatedCardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = contentModifier, content = content)
            }
        }
        CardVariant.Filled -> {
            Card(
                modifier = cardModifier,
                shape = shape,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(modifier = contentModifier, content = content)
            }
        }
        CardVariant.Outlined -> {
            OutlinedCard(
                modifier = cardModifier,
                shape = shape,
                colors = CardDefaults.outlinedCardColors(),
                border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = contentModifier, content = content)
            }
        }
    }
}
