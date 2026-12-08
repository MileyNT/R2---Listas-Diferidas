# R2 — Listas Diferidas: Sabores de México

App Android en **Jetpack Compose (Kotlin)** para la actividad **R2 — Listas
diferidas** de la materia **Programación para Dispositivos Móviles**
(CUVALLES, UdeG — prof. Jorge Ernesto Castillo Rizo).

Alumna: **Emily Nohemi Ramirez Ojeda**.

## Qué hace la app

**Sabores de México** es un catálogo de comida mexicana con **120 platillos**
en **5 categorías** (Antojitos, Sopas y caldos, Platos fuertes, Postres y
Bebidas), 24 por categoría. Cada platillo se muestra en una tarjeta con su
nombre, descripción, precio aproximado en pesos mexicanos y región de origen.

## Cómo cumple la consigna (listas diferidas)

La consigna de la actividad solo dice "Actividad planteada en clase", así
que la app demuestra las listas diferidas de Jetpack Compose de tres formas:

1. **LazyColumn vertical con carga diferida:** el catálogo tiene 120
   elementos, pero la lista no los compone todos de golpe. Al inicio solo se
   muestran los primeros **20**; el botón **"Cargar más"** del final de la
   lista añade **20 elementos más** cada vez que se pulsa, hasta agotar el
   catálogo. El contador **"Mostrando X de Y platillos"** indica en todo
   momento cuántos elementos hay cargados y cuántos hay en total.
2. **LazyRow horizontal de categorías:** una fila deslizable con los chips
   *Todas*, *Antojitos*, *Sopas y caldos*, *Platos fuertes*, *Postres* y
   *Bebidas*. Al elegir una categoría, la lista se filtra a esa categoría y
   la carga por lotes vuelve a empezar desde los primeros 20 de ella
   (24 por categoría: un lote de 20 y uno final de 4).
3. **Solo se compone lo visible:** al ser `LazyColumn` y `LazyRow`, Compose
   solo crea en pantalla los elementos que el usuario está viendo, que es
   justo lo que hace "diferidas" a estas listas.

Los 120 platillos se generan en código (sin red ni base de datos) en
`data/Platillo.kt`.

## Estructura del proyecto

```
app/src/main/java/com/example/r2listasdiferidas/
├── MainActivity.kt          # Actividad principal, aplica el tema
├── data/
│   └── Platillo.kt          # Modelo Platillo, categorías y catálogo de 120
└── ui/
    ├── ListaScreen.kt       # Pantalla: LazyRow + LazyColumn + Cargar más
    └── theme/
        ├── Color.kt         # Paleta morada (Material 3)
        ├── Theme.kt         # Tema claro/oscuro con color dinámico
        └── Type.kt          # Tipografía
```

## Requisitos

- Android Studio (Giraffe o superior recomendado)
- `compileSdk 34`, `minSdk 24`, Kotlin 1.9.24, AGP 8.2.2, Compose BOM 2024.09.00
- Sin permisos especiales ni conexión a internet en tiempo de ejecución.

## Cómo correrla

1. Abrir el proyecto en Android Studio.
2. Sincronizar Gradle.
3. Ejecutar en un emulador o dispositivo físico (API 24 o superior).
