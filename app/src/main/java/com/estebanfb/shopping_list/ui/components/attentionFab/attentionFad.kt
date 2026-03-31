package com.estebanfb.shopping_list.ui.components.attentionFab

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun AttentionFab(
    onClick: () -> Unit,
    icon: ImageVector,
    contentDescription: String
) {
    val scope = rememberCoroutineScope()

    val scaleAnim = remember { Animatable(1f) }
    val translationYAnim = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        while (true) {
            delay(5000)
            scope.launch {
                scaleAnim.animateTo(1.3f, animationSpec = tween(300))
                translationYAnim.animateTo(-40f, animationSpec = tween(300))
                scaleAnim.animateTo(1f, animationSpec = tween(300))
                translationYAnim.animateTo(0f, animationSpec = tween(300))
            }
        }
    }

    FloatingActionButton(
        onClick = onClick,
        modifier = Modifier.graphicsLayer {
            scaleX = scaleAnim.value
            scaleY = scaleAnim.value
            translationY = translationYAnim.value
        }
    ) {
        Icon(icon, contentDescription = contentDescription)
    }
}
