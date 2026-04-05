package com.estebanfb.shopping_list.ui.components.card
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.estebanfb.shopping_list.data.database.entities.ListaEntity
import com.estebanfb.shopping_list.utils.SoundManager
import com.estebanfb.shopping_list.utils.SoundType
import com.estebanfb.shopping_list.utils.emojiReaction

// ... imports ...

@Composable
fun ListaCard(
    lista: ListaEntity,
    navController: NavController,
    onDelete: () -> Unit,
    onEdit: () -> Unit,
    onItemsClick: () -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    var context = LocalContext.current
    val soundManager = remember { SoundManager(context) }
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onItemsClick() },
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primary,
           contentColor = MaterialTheme.colorScheme.onPrimaryContainer
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    )  {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // 1. ENVOLVEMOS EL NOMBRE EN UN ROW CON WEIGHT(1f)
                // Esto obliga al texto a ocupar solo el espacio disponible
                // sin empujar a los iconos de la derecha.
                Row(
                    modifier = Modifier.weight(1f), // 👈 IMPORTANTE
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = emojiReaction(lista.tipo),
                        style = MaterialTheme.typography.titleLarge
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    Column {
                        Text(
                            text = lista.nombre,
                            style = MaterialTheme.typography.titleMedium,
                            maxLines = 2, // 👈 Evita que el nombre use dos líneas y rompa el diseño
                            overflow = TextOverflow.Ellipsis // Añade "..." si es muy largo
                        )
                        Text(
                            text = lista.tipo,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.Gray
                        )
                    }
                }

                // 2. LOS ICONOS AHORA TENDRÁN SU ESPACIO ASEGURADO
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { navController.navigate("comprar/${lista.id}/${lista.tipo}") }) {
                        Icon(Icons.Filled.ShoppingCart, "Comprar", tint =  MaterialTheme.colorScheme.onTertiary
                        )
                    }

                    IconButton(onClick = { expanded = !expanded }) {
                        Icon(
                            imageVector = Icons.Filled.ExpandMore,
                            contentDescription = "Opciones",
                            modifier = Modifier.graphicsLayer {
                                rotationZ = if (expanded) 180f else 0f
                            }
                        )
                    }
                }
            }
            // ... resto del AnimatedVisibility para editar/borrar ...

            LaunchedEffect(expanded) {
                if (expanded) {
                    soundManager.play(SoundType.VIENTO)
                }
            }

            AnimatedVisibility(
                visible = expanded,
                enter = expandVertically(),
                exit = shrinkVertically()

            ) {
                Column {

                    Divider()

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {

                        IconButton(onClick = onEdit) {
                            Icon(Icons.Filled.Edit, contentDescription = "Editar")
                        }

                        IconButton(onClick = onDelete) {
                            Icon(
                                Icons.Filled.Delete,
                                contentDescription = "Borrar",
                                tint = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                }
            }
        }
    }
}