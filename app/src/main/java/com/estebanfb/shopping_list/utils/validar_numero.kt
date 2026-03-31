package com.estebanfb.shopping_list.utils

fun validarNumero(input: String): String {

    var limpio = input.trim()


    limpio = limpio.replace("\n", "")

     limpio = limpio.replace(" ", "")

    val regex = Regex("^[0-9]*\\.?[0-9]*$")
    return if (regex.matches(limpio)) limpio else ""
}
