package com.estebanfb.shopping_list.viewmodel

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import com.estebanfb.shopping_list.data.model.SearchResult
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.estebanfb.shopping_list.data.database.entities.CategoryEntity
import com.estebanfb.shopping_list.data.database.entities.ComprasEntity
import com.estebanfb.shopping_list.data.database.entities.HistoryEntity
import com.estebanfb.shopping_list.data.database.entities.ListaEntity
import com.estebanfb.shopping_list.data.database.entities.ProductEntity
import com.estebanfb.shopping_list.data.repository.ListaRepository
import com.estebanfb.shopping_list.data.database.dao.CategoryTotal
import com.estebanfb.shopping_list.data.database.dao.ProductRank
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import java.text.SimpleDateFormat
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.*

class ListaViewModel(
    private val repository: ListaRepository
) : ViewModel() {

    fun obtenerCategorias(listaId: Int): Flow<List<CategoryEntity>> {
        return repository.obtenerCategorias(listaId)
    }

    val listas: Flow<List<ListaEntity>> = repository.obtenerListas()

    fun obtenerLista(id: Int): Flow<ListaEntity?> {
        return repository.obtenerListaFlow(id)
    }

    fun agregarLista(nombre: String, tipo: String) {
        viewModelScope.launch {
            val nuevaLista = ListaEntity(nombre = nombre, tipo = tipo)
            repository.insertarLista(nuevaLista)
        }
    }

    fun borrarLista(lista: ListaEntity) {
        viewModelScope.launch {
            repository.eliminarLista(lista)
        }
    }

    fun editarLista(lista: ListaEntity) {
        viewModelScope.launch {
            repository.actualizarLista(lista)
        }
    }

    fun agregarCategoria(nombre: String, listaId: Int) {
        viewModelScope.launch {
            val nuevaCategoria = CategoryEntity(name = nombre, listaId = listaId)
            repository.insertarCategoria(nuevaCategoria)
        }
    }

    fun borrarCategoria(categoria: CategoryEntity) {
        viewModelScope.launch {
            repository.eliminarCategoria(categoria)
        }
    }

    fun obtenerProductos(categoriaId: Int): Flow<List<ProductEntity>> {
        return repository.obtenerProductos(categoriaId)
    }

    fun agregarProducto(
        nombre: String,
        cantidad: String,
        categoriaId: Int,
        subCategoriaSeleccionada: String
    ) {
        viewModelScope.launch {
            val nuevoProducto = ProductEntity(
                name = nombre,
                quantity = cantidad,
                categoryId = categoriaId
            )
            repository.insertarProducto(nuevoProducto)
        }
    }

    fun agregarCompra(nombre: String, cantidad: String, categoriaId: Int, categoria: String, listaId: Int) {
        viewModelScope.launch {
            val compra = ComprasEntity(
                nombreProducto = nombre,
                cantidad = cantidad,
                categoriaId = categoriaId,
                categoria = categoria,
                listaId = listaId
            )
            repository.insertarCompra(compra)
        }
    }

    fun borrarProducto(producto: ProductEntity) {
        viewModelScope.launch {
            repository.eliminarProducto(producto)
            repository.eliminarCompraPorNombreYCat(nombre = producto.name, catId = producto.categoryId)
        }
    }


    fun actualizarCheckCompra(compraId: Int, comprado: Boolean, tipoLista: String) {
        viewModelScope.launch {
            val todasLasCompras = repository.obtenerTodasLasCompras()
            todasLasCompras.find { it.id == compraId }?.let { compra ->
                repository.actualizarCompra(compra.copy(comprado = comprado))

                if (tipoLista == "Supermercado") {
                    if (comprado) {
                        repository.insertarHistorial(
                            HistoryEntity(
                                compraId = compra.id, // 👈 Guardamos el ID
                                nombreProducto = compra.nombreProducto,
                                cantidad = compra.cantidad.replace(",", ".").toDoubleOrNull() ?: 1.0,
                                precio = compra.precio?.replace(",", ".")?.toDoubleOrNull() ?: 0.0,
                                categoria = compra.categoria,
                                tienda = compra.tiendaOrigen,
                                fecha = System.currentTimeMillis(),
                                tipoLista = tipoLista
                            )
                        )
                    } else {
                        repository.eliminarDelHistorialPorCompra(compraId)
                    }
                }
            }
        }
    }

    fun obtenerComprasPorLista(listaId: Int): Flow<List<ComprasEntity>> {
        return repository.obtenerComprasPorLista(listaId)
    }

    fun actualizarPrecioCompra(compraId: Int, precio: String) {
        viewModelScope.launch {
            val compras = repository.obtenerTodasLasCompras()
            compras.find { it.id == compraId }?.let { compra ->
                repository.actualizarCompra(compra.copy(precio = precio))
            }
        }
    }

    fun obtenerComprasPorCategoria(categoriaId: Int): Flow<List<ComprasEntity>> {
        return repository.obtenerCompras(categoriaId)
    }

    var mostrarDialogDuplicado by mutableStateOf(false)

    fun agregarProductoConValidacion(
        nombre: String,
        cantidad: String,
        categoriaId: Int,
        nombreCategoria: String,
        listaId: Int,
        productosActuales: List<ProductEntity>
    ) {
        val existe = productosActuales.any { it.name.equals(nombre.trim(), ignoreCase = true) }
        if (existe) {
            mostrarDialogDuplicado = true
        } else {
            agregarProducto(nombre, cantidad, categoriaId, nombreCategoria)
            agregarCompra(nombre, cantidad, categoriaId, nombreCategoria, listaId)
        }
    }

    fun editarProductoCompleto(
        producto: ProductEntity,
        nuevoNombre: String,
        nuevaCantidad: String,
        nombreCategoria: String,
        listaId: Int
    ) {
        viewModelScope.launch {
            val nombreViejo = producto.name
            val catId = producto.categoryId
            // Actualizamos el producto en la tabla de productos
            repository.actualizarProducto(producto.copy(name = nuevoNombre, quantity = nuevaCantidad))

            // Buscamos compras existentes que pertenezcan a la misma lista y coincidan con el nombre viejo y categoria
            val todasLasCompras = repository.obtenerTodasLasCompras()
            var comprasAActualizar = todasLasCompras.filter {
                it.nombreProducto.equals(nombreViejo, ignoreCase = true) && it.categoriaId == catId && it.listaId == listaId
            }

            if (comprasAActualizar.isEmpty()) {
                // Intentamos una búsqueda más laxa (contains) para cubrir variaciones
                comprasAActualizar = todasLasCompras.filter {
                    it.nombreProducto.contains(nombreViejo, ignoreCase = true) && it.categoriaId == catId && it.listaId == listaId
                }
            }

            if (comprasAActualizar.isNotEmpty()) {
                // Actualizamos cada compra encontrada preservando precio y tiendaOrigen
                comprasAActualizar.forEach { compra ->
                    Log.d("ListaViewModel", "Actualizando compra id=${compra.id} para producto '$nombreViejo' -> '$nuevoNombre' cantidad=$nuevaCantidad")
                    repository.actualizarCompra(
                        compra.copy(
                            nombreProducto = nuevoNombre,
                            cantidad = nuevaCantidad
                        )
                    )
                }
            } else {
                Log.d("ListaViewModel", "No se encontraron compras para producto '$nombreViejo' en listaId=$listaId categoriaId=$catId; insertando nueva compra")
                // Si no existe una compra para esa lista, insertamos una nueva (comportamiento previo)
                agregarCompra(nuevoNombre, nuevaCantidad, catId, nombreCategoria, listaId)
            }
        }
    }

    fun obtenerProgresoCategoria(categoriaId: Int): Flow<Pair<Int, Int>> {
        return repository.obtenerCompras(categoriaId).map { lista ->
            Pair(lista.count { it.comprado }, lista.size)
        }
    }

    var queryBusqueda by mutableStateOf("")
    var resultadosBusqueda by mutableStateOf<List<SearchResult>>(emptyList())
        private set

    fun realizarBusqueda(query: String) {
        queryBusqueda = query
        if (query.isBlank()) {
            resultadosBusqueda = emptyList()
            return
        }
        viewModelScope.launch {
            repository.buscarProducto(query).collect { listaRaw ->
                val procesados = listaRaw.mapNotNull { raw ->
                    val precioNum = raw.precio?.replace(",", ".")?.toDoubleOrNull()
                    if (precioNum != null) {
                        SearchResult(productoNombre = raw.productoNombre, precio = precioNum, nombreLista = raw.nombreLista)
                    } else null
                }.sortedBy { it.precio }
                resultadosBusqueda = procesados.mapIndexed { index, item ->
                    if (index == 0) item.copy(esElMasBarato = true) else item
                }
            }
        }
    }

    private val _filtroTipo = MutableStateFlow("Todas")
    val filtroTipo = _filtroTipo

    fun establecerFiltro(tipo: String) {
        _filtroTipo.value = tipo
    }

    @OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
    val listasFiltradas: Flow<List<ListaEntity>> = _filtroTipo.flatMapLatest { tipo ->
        repository.obtenerListas().map { listaCompleta ->
            if (tipo == "Todas") listaCompleta else listaCompleta.filter { it.tipo == tipo }
        }
    }

    var mostrarDialogSinReferencias by mutableStateOf(false)

    var ultimaListaCreadaId by mutableStateOf(0)
        private set

    fun clearUltimaListaCreadaId() {
        ultimaListaCreadaId = 0
    }

    fun crearListaInteligente(tipo: String) {
        viewModelScope.launch {
            val productosMasBaratos = repository.obtenerProductosMasBaratos(tipo)

            val sdf = SimpleDateFormat("dd/MM HH:mm", Locale.getDefault())
            val fechaActual = sdf.format(Date())
            val nombreNuevaLista = "✨ $tipo ($fechaActual)"

            try {
                // Insertamos la lista siempre para que el usuario la vea aunque no haya referencias
                val nuevaListaIdLong = repository.insertarLista(
                    ListaEntity(nombre = nombreNuevaLista, tipo = tipo)
                )
                val nuevaListaId = nuevaListaIdLong.toInt()

                // Guardamos el id para que la UI pueda reaccionar (debug/navegación)
                ultimaListaCreadaId = nuevaListaId
                Log.d("ListaViewModel", "Lista inteligente creada id=$nuevaListaId nombre=$nombreNuevaLista tipo=$tipo")

                // Aseguramos que el filtro muestre todas las listas para que la lista sea visible
                _filtroTipo.value = "Todas"

                if (productosMasBaratos.isEmpty()) {
                    // No había precios de referencia; informamos y salimos dejando la lista creada vacía
                    mostrarDialogSinReferencias = true
                    return@launch
                }

                val mapaCategorias = mutableMapOf<String, Int>()

                try {
                    productosMasBaratos.forEach { productoBarato ->
                        val catNombre = productoBarato.categoria
                        if (!mapaCategorias.containsKey(catNombre)) {
                            val idGenerado: Long = repository.insertarCategoria(
                                CategoryEntity(name = catNombre, listaId = nuevaListaId)
                            )
                            mapaCategorias[catNombre] = idGenerado.toInt()
                        }

                        val nuevaCatIdParaEsteProducto = mapaCategorias[catNombre]!!

                        repository.insertarProducto(
                            ProductEntity(
                                name = productoBarato.nombreProducto,
                                quantity = productoBarato.cantidad,
                                categoryId = nuevaCatIdParaEsteProducto
                            )
                        )

                        repository.insertarCompra(
                            ComprasEntity(
                                nombreProducto = productoBarato.nombreProducto,
                                cantidad = productoBarato.cantidad,
                                categoria = catNombre,
                                categoriaId = nuevaCatIdParaEsteProducto,
                                precio = productoBarato.precio,
                                listaId = nuevaListaId,
                                tiendaOrigen = productoBarato.nombreTienda
                            )
                        )
                    }
                } catch (e: Exception) {
                    Log.e("ListaViewModel", "Error insertando items para lista inteligente", e)
                    // Si ocurre cualquier error (p. ej. columna ausente), avisamos al usuario
                    mostrarDialogSinReferencias = true
                }

            } catch (e: Exception) {
                Log.e("ListaViewModel", "Error creando lista inteligente", e)
                mostrarDialogSinReferencias = true
            }
        }
    }

    fun obtenerEstadisticasMes(mes: Int, anio: Int): Flow<List<CategoryTotal>> {
        val calendar = Calendar.getInstance()
        calendar.set(anio, mes, 1, 0, 0, 0)
        val start = calendar.timeInMillis
        calendar.set(anio, mes, calendar.getActualMaximum(Calendar.DAY_OF_MONTH), 23, 59, 59)
        val end = calendar.timeInMillis
        return repository.obtenerTotalesPorCategoria(start, end)
    }

    fun obtenerRankingProductos(mes: Int, anio: Int): Flow<List<ProductRank>> {
        val calendar = Calendar.getInstance()
        calendar.set(anio, mes, 1, 0, 0, 0)
        val start = calendar.timeInMillis
        calendar.set(anio, mes, calendar.getActualMaximum(Calendar.DAY_OF_MONTH), 23, 59, 59)
        val end = calendar.timeInMillis
        return repository.obtenerProductosRanking(start, end)
    }

      fun obtenerComparativoMeses(cantidad: Int = 3): Flow<List<Pair<String, Double>>> {
        val calendar = Calendar.getInstance()
        val resultados = mutableListOf<Flow<Pair<String, Double>>>()

        for (i in 0 until cantidad) {
            val tempCalendar = calendar.clone() as Calendar
            tempCalendar.add(Calendar.MONTH, -i)

            val mesNombre = SimpleDateFormat("MMMM", Locale.getDefault()).format(tempCalendar.time)
            val anio = tempCalendar.get(Calendar.YEAR)
            val mes = tempCalendar.get(Calendar.MONTH)
  val flowMes = obtenerEstadisticasMes(mes, anio).map { lista ->
                mesNombre.replaceFirstChar { it.uppercase() } to lista.sumOf { it.total }
            }
            resultados.add(flowMes)
        }
   return combine(resultados) { it.toList().reversed() }


    }

    init {
        realizarMantenimientoHistorial()
    }

    private fun realizarMantenimientoHistorial() {
        viewModelScope.launch {
            val unAnioEnMilis = 365L * 24 * 60 * 60 * 1000
            val limite = System.currentTimeMillis() - unAnioEnMilis
            repository.limpiarHistorialAntiguo(limite)
        }
    }
    private val prefs = repository.getSharedPreferences()

    var balanceBilletera by mutableStateOf(prefs.getFloat("balance", 0f).toDouble())
        private set

    fun actualizarBalance(nuevoMonto: Double) {
        balanceBilletera = nuevoMonto
        prefs.edit().putFloat("balance", nuevoMonto.toFloat()).apply() // 👈 Guardar
    }
    fun finalizarLista(listaId: Int) {
        viewModelScope.launch {

            val lista = repository.obtenerListaPorId(listaId)
            lista?.let {
                // Marcar lista como completa y archivada para que la UI quede no editable
                repository.actualizarLista(it.copy(completa = true, archivada = true))
            }
        }
    }
    @RequiresApi(Build.VERSION_CODES.O)
  /*  fun repetirLista(listaId: Int) {

        val formato = DateTimeFormatter.ofPattern("ddMM/HHmm")
        val fechaHora = LocalDateTime.now().format(formato)
        val repe = "\uD83D\uDD01"

        viewModelScope.launch {
            val listaVieja = repository.obtenerListaPorId(listaId) ?: return@launch

            val nuevaListaId = repository.insertarLista(
                ListaEntity(
                    nombre = "${listaVieja.nombre} $repe $fechaHora",
                    tipo = listaVieja.tipo,
                    completa = false,
                    archivada = false
                )
            ).toInt()*/
    fun repetirLista(listaId: Int) {

        viewModelScope.launch {

            val listaVieja = repository.obtenerListaPorId(listaId) ?: return@launch

            val nombreBase = listaVieja.nombre.substringBefore(" (copia")

            val listasSimilares = repository.obtenerListasSimilares(nombreBase)

            // 🔥 REEMPLAZÁS ESTA PARTE ↓↓↓

            val numeros = listasSimilares.mapNotNull {
                val regex = Regex("""\Q$nombreBase\E \(copia (\d+)\)""")
                val match = regex.find(it.nombre)
                match?.groupValues?.get(1)?.toIntOrNull()
            }

            val maxNumero = numeros.maxOrNull() ?: 0

            val nuevoNombre = "$nombreBase (copia ${maxNumero + 1})"

            // 🔥 FIN DEL CAMBIO ↑↑↑

            val nuevaListaId = repository.insertarLista(
                ListaEntity(
                    nombre = nuevoNombre,
                    tipo = listaVieja.tipo,
                    completa = false,
                    archivada = false
                )
            ).toInt()
            repository.obtenerCategoriasSincrono(listaId).forEach { catVieja ->
                val nuevaCatId = repository.insertarCategoria(
                    CategoryEntity(name = catVieja.name, listaId = nuevaListaId)
                ).toInt()

                repository.obtenerProductosSincrono(catVieja.id).forEach { prodViejo ->
                    repository.insertarProducto(
                        ProductEntity(
                            name = prodViejo.name,
                            quantity = prodViejo.quantity,
                            categoryId = nuevaCatId
                        )
                    )

                    repository.insertarCompra(
                        ComprasEntity(
                            nombreProducto = prodViejo.name,
                            cantidad = prodViejo.quantity,
                            categoria = catVieja.name,
                            categoriaId = nuevaCatId,
                            listaId = nuevaListaId
                        )
                    )
                }
            }
        }
    }

}
