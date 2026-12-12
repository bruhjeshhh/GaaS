package com.brajesh.gaas.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.brajesh.gaas.network.UpdateState

/**
 * "A new GaaS is out" banner. Deliberately the only place the app nags: it
 * disappears on dismiss, on update, and once a *newer* version is dismissed.
 */
@Composable
fun UpdateBanner(
    update: UpdateState.Available,
    onGetIt: (String) -> Unit,
    onDismiss: () -> Unit
) {
    GaaSCard {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                "GaaS ${update.version} is out",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.weight(1f)
            )
            TextButton(onClick = { onGetIt(update.url) }) { Text("Get it") }
            IconButton(onClick = onDismiss) {
                Icon(Icons.Outlined.Close, contentDescription = "Dismiss update notice")
            }
        }
    }
}
