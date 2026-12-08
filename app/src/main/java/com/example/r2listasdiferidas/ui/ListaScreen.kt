package com.example.r2listasdiferidas.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.r2listasdiferidas.data.CATALOGO_COMPLETO
import com.example.r2listasdiferidas.data.Categoria
import com.example.r2listasdiferidas.data.Platillo
import com.example.r2listasdiferidas.data.TAMANO_LOTE
import com.example.r2listasdiferidas.ui.theme.R2ListasDiferidasTheme

/**
 * R2 - Listas Diferidas
 * Pantalla principal del catálogo "Sabores de México".
 *
 * Demuestra las listas diferidas (lazy lists) de Jetpack Compose:
 *
 * 1. LazyRow horizontal: chips de categorías (Todas + 5 categorías).
 *    Al elegir una categoría se filtra la lista y la carga por lotes
 *    vuelve a empezar desde el primer lote.
 * 2. LazyColumn vertical: solo compone en pantalla los elementos
 *    visibles. El catálogo tiene 120 platillos, pero nunca se
 *    renderizan todos a la vez.
 * 3. Carga diferida por lotes: al inicio se muestran 20 elementos.
 *    El botón "Cargar más" del final de la lista añade 20 más cada
 *    vez, hasta agotar el catálogo (o la categoría filtrada). El texto
 *    "Mostrando X de Y" indica en todo momento cuántos elementos hay
 *    cargados y cuántos hay en total.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaCatalogo() {
    // Categoría seleccionada en la LazyRow ("null" = Todas).
    var categoriaSeleccionada by rememberSaveable { mutableStateOf<Categoria?>(null) }

    // Cuántos elementos se han cargado hasta ahora (empieza con un lote).
    var cantidadVisible by rememberSaveable { mutableIntStateOf(TAMANO_LOTE) }

    // Lista filtrada según la categoría elegida.
    val listaFiltrada = remember(categoriaSeleccionada) {
        if (categoriaSeleccionada == null) {
            CATALOGO_COMPLETO
        } else {
            CATALOGO_COMPLETO.filter { it.categoria == categoriaSeleccionada }
        }
    }

    // Solo se muestran los elementos ya cargados; el resto aún no se
    // compone (carga diferida).
    val elementosVisibles = listaFiltrada.take(cantidadVisible)
    val quedanPorCargar = listaFiltrada.size - elementosVisibles.size

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Sabores de México") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingInterno ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingInterno)
        ) {
            // Subtítulo con el contador de la carga diferida.
            Text(
                text = "Mostrando ${elementosVisibles.size} de ${listaFiltrada.size} platillos",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )

            // LazyRow de categorías: filtra la LazyColumn.
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Chip "Todas".
                item {
                    ChipCategoria(
                        etiqueta = "Todas",
                        seleccionado = categoriaSeleccionada == null,
                        onClick = {
                            categoriaSeleccionada = null
                            cantidadVisible = TAMANO_LOTE
                        }
                    )
                }
                // Un chip por cada categoría.
                items(Categoria.entries) { categoria ->
                    ChipCategoria(
                        etiqueta = categoria.etiqueta,
                        seleccionado = categoriaSeleccionada == categoria,
                        onClick = {
                            categoriaSeleccionada = categoria
                            cantidadVisible = TAMANO_LOTE
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // LazyColumn vertical con el catálogo y el botón "Cargar más".
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(
                    items = elementosVisibles,
                    key = { platillo -> platillo.id }
                ) { platillo ->
                    TarjetaPlatillo(platillo)
                }

                // Pie de la lista: botón para cargar el siguiente lote o
                // aviso de que ya se cargó todo.
                item {
                    if (quedanPorCargar > 0) {
                        Button(
                            onClick = {
                                cantidadVisible = (cantidadVisible + TAMANO_LOTE)
                                    .coerceAtMost(listaFiltrada.size)
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Add,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Cargar más ($quedanPorCargar restantes)")
                        }
                    } else {
                        Text(
                            text = "Ya viste todo el catálogo",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 16.dp)
                        )
                    }
                }
            }
        }
    }
}

/** Chip de categoría para la LazyRow (con marca de selección). */
@Composable
private fun ChipCategoria(
    etiqueta: String,
    seleccionado: Boolean,
    onClick: () -> Unit
) {
    FilterChip(
        selected = seleccionado,
        onClick = onClick,
        label = { Text(etiqueta) },
        leadingIcon = if (seleccionado) {
            {
                Icon(
                    imageVector = Icons.Filled.Check,
                    contentDescription = null,
                    modifier = Modifier.size(FilterChipDefaults.IconSize)
                )
            }
        } else {
            null
        }
    )
}

/** Tarjeta de un platillo: nombre, descripción, precio y región. */
@Composable
private fun TarjetaPlatillo(platillo: Platillo) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.Top
        ) {
            Icon(
                imageVector = Icons.Filled.Restaurant,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier
                    .size(40.dp)
                    .padding(end = 12.dp)
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = platillo.nombre,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = platillo.descripcion,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(top = 4.dp)
                )
                Row(
                    modifier = Modifier.padding(top = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Filled.Place,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = platillo.region,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.weight(1f))
                    Text(
                        text = "$${"%.2f".format(platillo.precio)} MXN",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                Text(
                    text = platillo.categoria.etiqueta,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PantallaCatalogoPreview() {
    R2ListasDiferidasTheme {
        PantallaCatalogo()
    }
}
