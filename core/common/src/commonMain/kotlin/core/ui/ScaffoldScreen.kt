package core.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import news.core.common.generated.resources.Res
import news.core.common.generated.resources.arrow_back_icon
import org.jetbrains.compose.resources.painterResource

@Composable
fun DrawScaffold(
    title: String,
    enableBack: Boolean = false,
    onNavigateUp: () -> Unit = {},
    screen: @Composable () -> Unit
) {
    Scaffold(
        modifier = Modifier
            .background(Color.White),
        topBar = { PageTitle(title, enableBack, onNavigateUp) }
    ) { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding)
        ) {
            screen()
        }
    }
}

@Composable
private fun PageTitle(title: String, enableBack: Boolean, onNavigateUp: () -> Unit) {
    CenterAlignedTopAppBar(
        title = {
            Text(
                text = title,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                color = Color.Black,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        },
        navigationIcon = {
            if (enableBack) {
                IconButton(
                    onClick = onNavigateUp
                ) {
                    Icon(
                        painter = painterResource(Res.drawable.arrow_back_icon),
                        contentDescription = null
                    )
                }
            }
        }
    )
}

@Composable
fun ShowProgressLoader() {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        CircularProgressIndicator(
            modifier = Modifier.size(56.dp),
            strokeWidth = 4.dp,
            color = MaterialTheme.colorScheme.primary,
        )
    }
}