package com.logicplayground.app.ui.playground

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.logicplayground.app.ui.components.LpDottedCanvas
import com.logicplayground.app.ui.components.LpIcons
import com.logicplayground.app.ui.components.LpTopBar

@Composable
fun PlaygroundScreen(onBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        LpTopBar(title = "Playground", onBack = onBack)
        LpDottedCanvas(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentAlignment = Alignment.Center,
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(32.dp),
            ) {
                Icon(
                    imageVector = LpIcons.FilePlus,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(56.dp),
                )
                Text(text = "Mulai eksperimen!", style = MaterialTheme.typography.titleSmall)
                Text(
                    text = "Susun block dan jalankan program kamu sendiri.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                )
                Text(
                    text = "Editor block segera hadir.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                )
            }
        }
    }
}