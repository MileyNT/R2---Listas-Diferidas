package com.example.r2listasdiferidas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.r2listasdiferidas.ui.PantallaCatalogo
import com.example.r2listasdiferidas.ui.theme.R2ListasDiferidasTheme

/**
 * R2 - Listas Diferidas (LazyColumn y LazyRow)
 * Programación para Dispositivos Móviles
 * Universidad de Guadalajara - CUVALLES
 *
 * La app es el catálogo "Sabores de México": 120 platillos mexicanos
 * en 5 categorías. Una LazyRow horizontal con las categorías filtra la
 * lista, y una LazyColumn vertical muestra el catálogo por lotes de 20
 * elementos (botón "Cargar más"), de modo que solo se componen en
 * pantalla los elementos visibles y los ya cargados.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            R2ListasDiferidasTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    PantallaCatalogo()
                }
            }
        }
    }
}
