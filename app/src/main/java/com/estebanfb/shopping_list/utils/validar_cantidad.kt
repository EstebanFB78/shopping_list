package com.estebanfb.shopping_list.utils
fun validarCantidad(input: String): String {
    val convertido = convertirTextoANumero(input)

    var limpio = convertido.trim()
    limpio = limpio.replace("\n", "")
    limpio = limpio.replace(" ", "")

    val regex = Regex("^[0-9]*([\\.,][0-9]*)?$")

    return if (regex.matches(limpio)) {
        limpio.replace(",", ".")
    } else {
        input.dropLast(1)
    }
}




fun convertirTextoANumero(texto: String): String {
    val mapa = mapOf(
        // 1–20
        "uno" to "1", "dos" to "2", "tres" to "3", "cuatro" to "4", "cinco" to "5",
        "seis" to "6", "siete" to "7", "ocho" to "8", "nueve" to "9", "diez" to "10",
        "once" to "11", "doce" to "12", "trece" to "13", "catorce" to "14", "quince" to "15",
        "dieciseis" to "16", "diecisiete" to "17", "dieciocho" to "18", "diecinueve" to "19",
        "veinte" to "20",

        // 21–29
        "veintiuno" to "21", "veintidos" to "22", "veintitrés" to "23", "veinticuatro" to "24",
        "veinticinco" to "25", "veintiseis" to "26", "veintisiete" to "27", "veintiocho" to "28",
        "veintinueve" to "29",

        // Decenas
        "treinta" to "30", "cuarenta" to "40", "cincuenta" to "50", "sesenta" to "60",
        "setenta" to "70", "ochenta" to "80", "noventa" to "90",

        // Centenas
        "cien" to "100", "ciento" to "100", "doscientos" to "200", "trescientos" to "300"
    )

    val limpio = texto.trim().lowercase()

    val numeroStr = mapa[limpio] ?: limpio

    val normalizado = numeroStr.replace(",", ".")

    val numero = normalizado.toDoubleOrNull()


    return if (numero != null && numero in 0.0..9000.0) {
        normalizado
    } else {
        ""
    }
}