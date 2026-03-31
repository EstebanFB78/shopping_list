package com.estebanfb.shopping_list.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.estebanfb.shopping_list.data.repository.ListaRepository

class ListaViewModelFactory(
    private val repository: ListaRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {

        if (modelClass.isAssignableFrom(ListaViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ListaViewModel(repository) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class")
    }
}