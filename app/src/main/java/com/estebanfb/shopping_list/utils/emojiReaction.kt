package com.estebanfb.shopping_list.utils

fun emojiReaction(tipoLista: String): String {

    return when (tipoLista) {

        "Supermercado" -> "🛒"
        "Farmacia" -> "💊"
        "Ferretería" -> "🔧"
        "Obra" -> "🧱"
        "Librería" -> "✏️"

        else -> "📋"
    }
}