package presentation.summary.screen

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
expect fun NewsWebView(url: String, modifier: Modifier = Modifier)