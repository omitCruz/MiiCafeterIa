package com.micm.micafeteria.detail

import com.micm.micafeteria.model.CoffeeRepository
import com.micm.micafeteria.model.VariedadCafe
import java.util.Locale

class DetailPresenter(
    private var view: DetailContract.View?,
    private val repository: CoffeeRepository
) : DetailContract.Presenter {

    private var currentCoffee: VariedadCafe? = null

    override fun onViewCreated(coffeeId: Int) {
        currentCoffee = repository.getCoffeeById(coffeeId)

        currentCoffee?.let { coffee ->
            view?.displayCoffeeDetails(
                name = coffee.nombre,
                description = coffee.descripcion,
                price = String.format(Locale.US, "$%.2f", coffee.precio),
                stock = "Stock disponible: ${coffee.stock}"
            )
            // Calculamos el total inicial (con cantidad 0)
            onQuantityChanged("0")
        } ?: {
            // Manejar error si no se encuentra el café (opcional)
        }
    }

    override fun onQuantityChanged(quantityText: String) {
        val coffee = currentCoffee ?: return
        val quantity = quantityText.toIntOrNull() ?: 0

        if (quantity > coffee.stock) {
            // Caso 1: Cantidad supera el stock
            view?.showStockError(coffee.stock)
            view?.updateTotal("$0.00")
            view?.setTotalColor(true) // Poner total en rojo
        } else {
            // Caso 2: Cantidad es válida
            view?.hideStockError()
            val total = quantity * coffee.precio
            view?.updateTotal(String.format(Locale.US, "$%.2f", total))
            view?.setTotalColor(false) // Poner total en color normal
        }
    }

    override fun onDestroy() {
        view = null
    }
}