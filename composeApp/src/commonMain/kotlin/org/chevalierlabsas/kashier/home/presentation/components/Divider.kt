package org.chevalierlabsas.kashier.home.presentation.components

import androidx.compose.ui.Alignment
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun SectionDivider(
    title: String,
    isExpanded: Boolean,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(text = title)
            Spacer(Modifier.weight(1f))
            Button(onClick = onToggle) {
                Text(if (isExpanded) "^" else "v")
            }
        }

        Divider(Modifier.padding(top = 8.dp))
    }
}

@Preview
@Composable
fun SectionDividerPreview() {
    Surface {
        SectionDivider(
            title = "Semua Barang",
            isExpanded = true,
            onToggle = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}
