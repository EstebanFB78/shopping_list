
package com.estebanfb.shopping_list.utils

import android.content.Context
import android.media.MediaPlayer
import com.estebanfb.shopping_list.R

enum class SoundType {
    AGREGAR,
    VIENTO,
    FINAL_COMPRA,
    LISTA_MAGICA,
    CHECK_PRODUCTOS,
    TOQUES
}
class SoundManager(private val context: Context) {

    fun play(sound: SoundType) {
        val resId = when (sound) {
            SoundType.AGREGAR -> R.raw.agregar_prod
            SoundType.VIENTO -> R.raw.viento
            SoundType.FINAL_COMPRA -> R.raw.final_compra
            SoundType.LISTA_MAGICA -> R.raw.lista_magica
            SoundType.CHECK_PRODUCTOS -> R.raw.check_productos
            SoundType.TOQUES -> R.raw.toques
        }

        MediaPlayer.create(context, resId)?.apply {
            setOnCompletionListener { it.release() }
            start()
        }
    }
}