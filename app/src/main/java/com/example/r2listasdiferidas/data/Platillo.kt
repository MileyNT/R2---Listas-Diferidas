package com.example.r2listasdiferidas.data

/**
 * R2 - Listas Diferidas
 * Modelo de datos del catálogo "Sabores de México".
 *
 * Cada platillo tiene nombre, descripción, precio aproximado en pesos
 * mexicanos, región de origen y categoría. El catálogo completo tiene
 * 120 elementos (24 por categoría) y se genera en código, sin red ni
 * base de datos: la "carga diferida" de la app consiste en mostrarlos
 * por lotes de 20 en lugar de renderizar los 120 de golpe.
 */
enum class Categoria(val etiqueta: String) {
    ANTOJITOS("Antojitos"),
    SOPAS_Y_CALDOS("Sopas y caldos"),
    PLATOS_FUERTES("Platos fuertes"),
    POSTRES("Postres"),
    BEBIDAS("Bebidas")
}

data class Platillo(
    val id: Int,
    val nombre: String,
    val descripcion: String,
    val precio: Double,
    val region: String,
    val categoria: Categoria
)

/** Tamaño de cada lote de la carga diferida. */
const val TAMANO_LOTE = 20

/** Catálogo completo: 120 platillos, 24 por categoría. */
val CATALOGO_COMPLETO: List<Platillo> = buildList {
    var id = 1
    fun agregar(
        nombre: String,
        descripcion: String,
        precio: Double,
        region: String,
        categoria: Categoria
    ) {
        add(Platillo(id++, nombre, descripcion, precio, region, categoria))
    }

    // ---------- Antojitos (24) ----------
    agregar("Tacos al pastor", "Tortilla de maíz con carne al pastor, piña, cebolla y cilantro.", 45.0, "Ciudad de México", Categoria.ANTOJITOS)
    agregar("Tacos de canasta", "Tacos sudados de papa, frijol o chicharrón, con salsa verde.", 30.0, "Tlaxcala", Categoria.ANTOJITOS)
    agregar("Tacos de birria", "Tortilla dorada con birria de res, queso y consomé para remojar.", 60.0, "Jalisco", Categoria.ANTOJITOS)
    agregar("Tacos de carnitas", "Carnitas de cerdo confitadas, cebolla, cilantro y salsa.", 50.0, "Michoacán", Categoria.ANTOJITOS)
    agregar("Tacos de barbacoa", "Barbacoa de borrego cocida en penca de maguey, con consomé.", 55.0, "Hidalgo", Categoria.ANTOJITOS)
    agregar("Tacos de cochinita", "Cochinita pibil en achiote con cebolla morada encurtida.", 50.0, "Yucatán", Categoria.ANTOJITOS)
    agregar("Tacos de suadero", "Suadero doradito en comal, con cebolla, cilantro y limón.", 45.0, "Ciudad de México", Categoria.ANTOJITOS)
    agregar("Tacos dorados", "Tortillas rellenas de pollo o papa, fritas y bañadas en crema.", 40.0, "Sinaloa", Categoria.ANTOJITOS)
    agregar("Quesadillas", "Tortilla de maíz o harina con queso fundido y guisado al gusto.", 35.0, "Ciudad de México", Categoria.ANTOJITOS)
    agregar("Sopes", "Tortilla gruesa con frijoles, carne, lechuga, crema y queso.", 38.0, "Puebla", Categoria.ANTOJITOS)
    agregar("Gorditas", "Masa de maíz rellena de chicharrón, requesón o frijoles.", 30.0, "Zacatecas", Categoria.ANTOJITOS)
    agregar("Huaraches", "Masa alargada con frijoles, carne asada, nopales y queso.", 55.0, "Ciudad de México", Categoria.ANTOJITOS)
    agregar("Tlacoyos", "Masa azul rellena de haba o frijol, con nopales y queso.", 32.0, "Tlaxcala", Categoria.ANTOJITOS)
    agregar("Tamales", "Masa de maíz en hoja de maíz, de rajas, mole o dulce.", 25.0, "Veracruz", Categoria.ANTOJITOS)
    agregar("Tamales oaxaqueños", "Tamales de mole negro envueltos en hoja de plátano.", 28.0, "Oaxaca", Categoria.ANTOJITOS)
    agregar("Elotes", "Elote asado o hervido con mayonesa, queso y chile en polvo.", 30.0, "Ciudad de México", Categoria.ANTOJITOS)
    agregar("Esquites", "Granos de elote en vaso con mayonesa, queso, limón y chile.", 35.0, "Ciudad de México", Categoria.ANTOJITOS)
    agregar("Chilaquiles", "Totopos bañados en salsa verde o roja, con pollo y crema.", 65.0, "Ciudad de México", Categoria.ANTOJITOS)
    agregar("Enchiladas verdes", "Tortillas rellenas de pollo bañadas en salsa verde y crema.", 70.0, "Puebla", Categoria.ANTOJITOS)
    agregar("Enchiladas rojas", "Tortillas rellenas de queso bañadas en salsa de chile guajillo.", 65.0, "San Luis Potosí", Categoria.ANTOJITOS)
    agregar("Enchiladas suizas", "Enchiladas verdes gratinadas con queso, servidas con frijoles.", 85.0, "Ciudad de México", Categoria.ANTOJITOS)
    agregar("Tostadas de tinga", "Tostada crujiente con tinga de pollo, crema y queso.", 35.0, "Puebla", Categoria.ANTOJITOS)
    agregar("Tostadas de pata", "Tostada con pata de res en escabeche, lechuga y queso.", 30.0, "Jalisco", Categoria.ANTOJITOS)
    agregar("Memelas", "Tortilla gruesa de comal con asiento, frijoles y salsa.", 25.0, "Oaxaca", Categoria.ANTOJITOS)

    // ---------- Sopas y caldos (24) ----------
    agregar("Pozole rojo", "Caldo de maíz cacahuazintle con cerdo, chile guajillo y rábanos.", 90.0, "Guerrero", Categoria.SOPAS_Y_CALDOS)
    agregar("Pozole verde", "Pozole con salsa de chile verde, pepita y pollo.", 90.0, "Guerrero", Categoria.SOPAS_Y_CALDOS)
    agregar("Pozole blanco", "Pozole estilo Jalisco con cerdo y tostadas, sin chile en el caldo.", 85.0, "Jalisco", Categoria.SOPAS_Y_CALDOS)
    agregar("Caldo de gallina", "Caldo claro de gallina con arroz, garbanzo y verduras.", 75.0, "Puebla", Categoria.SOPAS_Y_CALDOS)
    agregar("Caldo tlalpeño", "Caldo de pollo con chipotle, garbanzo, elote y queso.", 80.0, "Ciudad de México", Categoria.SOPAS_Y_CALDOS)
    agregar("Sopa de tortilla", "Caldo de jitomate con tiras de tortilla frita, chile pasilla y queso.", 70.0, "Ciudad de México", Categoria.SOPAS_Y_CALDOS)
    agregar("Sopa de fideo", "Sopa de fideo dorado en caldo de jitomate, la de todos los días.", 45.0, "Todo México", Categoria.SOPAS_Y_CALDOS)
    agregar("Sopa de lima", "Caldo de pollo con lima, tortilla frita y chile habanero.", 75.0, "Yucatán", Categoria.SOPAS_Y_CALDOS)
    agregar("Sopa tarasca", "Sopa espesa de frijol con chile pasilla, crema y queso.", 65.0, "Michoacán", Categoria.SOPAS_Y_CALDOS)
    agregar("Sopa de hongos", "Sopa de hongos de temporada con epazote y chile de árbol.", 70.0, "Estado de México", Categoria.SOPAS_Y_CALDOS)
    agregar("Caldo de camarón", "Caldo picoso de camarón seco con verduras y chile guajillo.", 95.0, "Veracruz", Categoria.SOPAS_Y_CALDOS)
    agregar("Caldo de pescado", "Caldo de pescado fresco con jitomate, cebolla y chile.", 95.0, "Nayarit", Categoria.SOPAS_Y_CALDOS)
    agregar("Caldo de res", "Caldo de res con elote, papa, zanahoria y repollo.", 90.0, "Todo México", Categoria.SOPAS_Y_CALDOS)
    agregar("Caldo de queso", "Caldo de queso fresco con papa, chile verde y tortillas.", 70.0, "Sonora", Categoria.SOPAS_Y_CALDOS)
    agregar("Menudo", "Caldo de panza de res con maíz, chile y hierbabuena.", 85.0, "Chihuahua", Categoria.SOPAS_Y_CALDOS)
    agregar("Birria", "Caldo de birria de res o chivo con su consomé y tortillas.", 100.0, "Jalisco", Categoria.SOPAS_Y_CALDOS)
    agregar("Mole de olla", "Caldo de res con verduras y bolitas de masa en salsa de chile.", 85.0, "Ciudad de México", Categoria.SOPAS_Y_CALDOS)
    agregar("Sopa de elote", "Sopa cremosa de elote tierno con rajas poblanas.", 60.0, "Puebla", Categoria.SOPAS_Y_CALDOS)
    agregar("Sopa de nopales", "Sopa ligera de nopales con jitomate, cebolla y queso panela.", 55.0, "Ciudad de México", Categoria.SOPAS_Y_CALDOS)
    agregar("Crema de chile poblano", "Crema de chile poblano asado con elote y queso.", 65.0, "Puebla", Categoria.SOPAS_Y_CALDOS)
    agregar("Sopa de lentejas", "Sopa de lentejas con plátano macho, tocino y jitomate.", 55.0, "Todo México", Categoria.SOPAS_Y_CALDOS)
    agregar("Sopa de habas", "Sopa de habas secas con nopales y chile de árbol.", 50.0, "Estado de México", Categoria.SOPAS_Y_CALDOS)
    agregar("Caldo de mariscos", "Caldo de mariscos variados con jitomate y chile chipotle.", 120.0, "Veracruz", Categoria.SOPAS_Y_CALDOS)
    agregar("Sopa de verduras", "Sopa de verduras de temporada en caldo de pollo.", 50.0, "Todo México", Categoria.SOPAS_Y_CALDOS)

    // ---------- Platos fuertes (24) ----------
    agregar("Mole poblano", "Mole de chocolate y chiles con ajonjolí, servido con pollo.", 120.0, "Puebla", Categoria.PLATOS_FUERTES)
    agregar("Mole negro oaxaqueño", "Mole oscuro de chiles quemados con pavo o pollo.", 130.0, "Oaxaca", Categoria.PLATOS_FUERTES)
    agregar("Mole verde", "Mole de pepita, hierbas y chile verde con cerdo o pollo.", 110.0, "Oaxaca", Categoria.PLATOS_FUERTES)
    agregar("Mole coloradito", "Mole rojo de chile ancho con pollo y ajonjolí.", 115.0, "Oaxaca", Categoria.PLATOS_FUERTES)
    agregar("Chiles en nogada", "Chile poblano relleno de picadillo, bañado en nogada y granada.", 180.0, "Puebla", Categoria.PLATOS_FUERTES)
    agregar("Cochinita pibil", "Cerdo marinado en achiote y naranja agria, cocido bajo tierra.", 110.0, "Yucatán", Categoria.PLATOS_FUERTES)
    agregar("Carnitas michoacanas", "Cerdo confitado en cazo de cobre, con tortillas y salsa.", 100.0, "Michoacán", Categoria.PLATOS_FUERTES)
    agregar("Barbacoa de borrego", "Borrego cocido en horno de tierra con pencas de maguey.", 120.0, "Hidalgo", Categoria.PLATOS_FUERTES)
    agregar("Mixiotes", "Carne marinada en adobo, cocida en hoja de maguey al vapor.", 95.0, "Hidalgo", Categoria.PLATOS_FUERTES)
    agregar("Pescado a la talla", "Pescado asado a las brasas con adobo de chile guajillo.", 150.0, "Guerrero", Categoria.PLATOS_FUERTES)
    agregar("Huachinango a la veracruzana", "Huachinango en salsa de jitomate, aceituna y alcaparra.", 160.0, "Veracruz", Categoria.PLATOS_FUERTES)
    agregar("Camarones al mojo de ajo", "Camarones salteados con ajo, mantequilla y chile de árbol.", 170.0, "Sinaloa", Categoria.PLATOS_FUERTES)
    agregar("Arroz a la tumbada", "Arroz caldoso con mariscos, típico de Alvarado.", 140.0, "Veracruz", Categoria.PLATOS_FUERTES)
    agregar("Chile relleno", "Chile poblano relleno de queso o picadillo, capeado y en caldillo.", 85.0, "Puebla", Categoria.PLATOS_FUERTES)
    agregar("Enchiladas potosinas", "Enchiladas de masa con chile, rellenas de queso y fritas.", 75.0, "San Luis Potosí", Categoria.PLATOS_FUERTES)
    agregar("Tlayudas", "Tortilla grande y crujiente con frijoles, tasajo y quesillo.", 80.0, "Oaxaca", Categoria.PLATOS_FUERTES)
    agregar("Cecina de Yecapixtla", "Cecina de res asada al carbón con frijoles y queso.", 110.0, "Morelos", Categoria.PLATOS_FUERTES)
    agregar("Pacholas", "Tortitas de carne molida con chile, doradas en comal.", 70.0, "Jalisco", Categoria.PLATOS_FUERTES)
    agregar("Asado de boda", "Cerdo en salsa de chile ancho y naranja, plato de fiesta.", 100.0, "Zacatecas", Categoria.PLATOS_FUERTES)
    agregar("Discada norteña", "Mezcla de carnes asadas en disco con verduras y queso.", 130.0, "Chihuahua", Categoria.PLATOS_FUERTES)
    agregar("Cabrito al pastor", "Cabrito asado al carbón, servido con frijoles y tortillas.", 180.0, "Nuevo León", Categoria.PLATOS_FUERTES)
    agregar("Pollo en salsa de chipotle", "Pollo en salsa cremosa de chipotle con arroz blanco.", 95.0, "Puebla", Categoria.PLATOS_FUERTES)
    agregar("Nopales rellenos", "Nopales rellenos de queso y capeados, en caldillo de jitomate.", 70.0, "Ciudad de México", Categoria.PLATOS_FUERTES)
    agregar("Rajas con crema", "Rajas poblanas con elote y crema, con pollo o solas.", 75.0, "Puebla", Categoria.PLATOS_FUERTES)

    // ---------- Postres (24) ----------
    agregar("Flan napolitano", "Flan cremoso de huevo y vainilla con caramelo.", 45.0, "Todo México", Categoria.POSTRES)
    agregar("Churros con chocolate", "Churros de azúcar con chocolate caliente espeso.", 40.0, "Ciudad de México", Categoria.POSTRES)
    agregar("Pan de elote", "Pan dulce y húmedo de elote tierno.", 35.0, "Michoacán", Categoria.POSTRES)
    agregar("Arroz con leche", "Arroz con leche, canela y pasas, frío o tibio.", 30.0, "Todo México", Categoria.POSTRES)
    agregar("Capirotada", "Pan, piloncillo, queso y cacahuate, postre de Cuaresma.", 40.0, "Jalisco", Categoria.POSTRES)
    agregar("Jericallas", "Natilla horneada de huevo y vainilla, dorada por arriba.", 35.0, "Jalisco", Categoria.POSTRES)
    agregar("Buñuelos", "Buñuelos crujientes de harina con piloncillo y canela.", 30.0, "Todo México", Categoria.POSTRES)
    agregar("Cocadas", "Dulce de coco rallado con piloncillo, en horno o al sol.", 25.0, "Guerrero", Categoria.POSTRES)
    agregar("Mazapán", "Dulce de cacahuate prensado, el clásico de la De la Rosa.", 15.0, "Jalisco", Categoria.POSTRES)
    agregar("Alegrías", "Barritas de amaranto con miel y cacahuate.", 20.0, "Ciudad de México", Categoria.POSTRES)
    agregar("Palanquetas", "Palanqueta crujiente de cacahuate y piloncillo.", 20.0, "Todo México", Categoria.POSTRES)
    agregar("Dulce de leche", "Dulce de leche de cabra, suave y con canela.", 30.0, "Guanajuato", Categoria.POSTRES)
    agregar("Cajeta de Sayula", "Cajeta quemada de leche de cabra en frasco de barro.", 60.0, "Jalisco", Categoria.POSTRES)
    agregar("Jamoncillo", "Dulce de leche en forma de jamón, típico de Celaya.", 35.0, "Guanajuato", Categoria.POSTRES)
    agregar("Glorias", "Dulce de leche de cabra con nuez, envuelto en celofán.", 15.0, "Nuevo León", Categoria.POSTRES)
    agregar("Borrachitos", "Dulces de leche con licor, de colores y sabores.", 25.0, "Puebla", Categoria.POSTRES)
    agregar("Muéganos", "Cubitos de piloncillo con cacahuate, dulce de feria.", 25.0, "Puebla", Categoria.POSTRES)
    agregar("Ate con queso", "Ate de guayaba o membrillo con queso fresco.", 40.0, "Michoacán", Categoria.POSTRES)
    agregar("Nieve de garrafa", "Nieve artesanal de garrafa: limón, mamey o queso.", 35.0, "Jalisco", Categoria.POSTRES)
    agregar("Helado de mamey", "Helado cremoso de mamey con canela.", 45.0, "Ciudad de México", Categoria.POSTRES)
    agregar("Plátanos fritos", "Plátanos machos fritos con crema, queso y lechera.", 40.0, "Veracruz", Categoria.POSTRES)
    agregar("Camote enmielado", "Camote cocido en miel de piloncillo con canela.", 30.0, "Puebla", Categoria.POSTRES)
    agregar("Turrón de cacahuate", "Turrón de cacahuate con miel, dulce de Toluca.", 25.0, "Estado de México", Categoria.POSTRES)
    agregar("Rosca de Reyes", "Rosca dulce con ate y muñequitos, para el 6 de enero.", 120.0, "Todo México", Categoria.POSTRES)

    // ---------- Bebidas (24) ----------
    agregar("Horchata", "Agua fresca de arroz con canela y vainilla.", 25.0, "Todo México", Categoria.BEBIDAS)
    agregar("Jamaica", "Agua fresca de flor de jamaica, dulce o sin azúcar.", 25.0, "Todo México", Categoria.BEBIDAS)
    agregar("Tamarindo", "Agua fresca de tamarindo, agridulce y refrescante.", 25.0, "Todo México", Categoria.BEBIDAS)
    agregar("Agua de limón con chía", "Agua de limón con semillas de chía, clásica de comedor.", 25.0, "Todo México", Categoria.BEBIDAS)
    agregar("Tepache", "Bebida fermentada de piña con piloncillo y canela.", 30.0, "Jalisco", Categoria.BEBIDAS)
    agregar("Pulque", "Bebida fermentada de maguey, curado o natural.", 40.0, "Hidalgo", Categoria.BEBIDAS)
    agregar("Tequila", "Destilado de agave azul, blanco o reposado.", 80.0, "Jalisco", Categoria.BEBIDAS)
    agregar("Mezcal", "Destilado artesanal de agave, con sal de gusano y naranja.", 90.0, "Oaxaca", Categoria.BEBIDAS)
    agregar("Michelada", "Cerveza con limón, sal y salsas, servida en vaso escarchado.", 55.0, "Ciudad de México", Categoria.BEBIDAS)
    agregar("Café de olla", "Café de olla de barro con piloncillo y canela.", 30.0, "Veracruz", Categoria.BEBIDAS)
    agregar("Chocolate de metate", "Chocolate espumoso batido con molinillo, de metate.", 40.0, "Oaxaca", Categoria.BEBIDAS)
    agregar("Atole de vainilla", "Atole espeso de masa con vainilla, para el frío.", 25.0, "Todo México", Categoria.BEBIDAS)
    agregar("Atole de guayaba", "Atole de guayaba, dulce y perfumado.", 25.0, "Michoacán", Categoria.BEBIDAS)
    agregar("Champurrado", "Atole de chocolate con masa, clásico con tamales.", 30.0, "Ciudad de México", Categoria.BEBIDAS)
    agregar("Tejuino", "Bebida fermentada de maíz con limón, sal y chile.", 30.0, "Jalisco", Categoria.BEBIDAS)
    agregar("Tuba", "Bebida fermentada de palma de coco, con cacahuate.", 35.0, "Colima", Categoria.BEBIDAS)
    agregar("Rompope", "Licor cremoso de huevo, vainilla y canela.", 60.0, "Puebla", Categoria.BEBIDAS)
    agregar("Licor de damiana", "Licor dulce de damiana, típico de Baja California Sur.", 70.0, "Baja California Sur", Categoria.BEBIDAS)
    agregar("Agua de pepino", "Agua fresca de pepino con limón y hierbabuena.", 25.0, "Todo México", Categoria.BEBIDAS)
    agregar("Agua de sandía", "Agua fresca de sandía, dulce y muy refrescante.", 25.0, "Todo México", Categoria.BEBIDAS)
    agregar("Agua de melón", "Agua fresca de melón con un toque de limón.", 25.0, "Todo México", Categoria.BEBIDAS)
    agregar("Agua de piña", "Agua fresca de piña natural.", 25.0, "Todo México", Categoria.BEBIDAS)
    agregar("Clamato preparado", "Clamato con cerveza, limón y salsas, para la cruda.", 60.0, "Sinaloa", Categoria.BEBIDAS)
    agregar("Ponche de frutas", "Ponche caliente de frutas de temporada con piloncillo.", 35.0, "Todo México", Categoria.BEBIDAS)
}
