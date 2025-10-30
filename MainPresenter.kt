package com.micm.micafeteria.main

import com.micm.micafeteria.model.CoffeeRepository
import com.micm.micafeteria.model.VariedadCafe

class MainPresenter(
    private var view: MainContract.View?,
    private val repository: CoffeeRepository
) : MainContract.Presenter {

    private var coffeeList: List<VariedadCafe> = emptyList()
    private var selectedCoffeeId: Int? = null

    override fun onViewCreated() {
        coffeeList = repository.getCoffeeList()
        val names = coffeeList.map { it.nombre }
        view?.showCoffeeNames(names)

        // Seleccionamos el primero por defecto
        selectedCoffeeId = coffeeList.firstOrNull()?.id
    }

    override fun onSpinnerItemSelected(position: Int) {
        selectedCoffeeId = coffeeList.getOrNull(position)?.id
    }

    override fun onDetailButtonClicked() {
        // Solo navega si hay un ID seleccionado válidamente
        selectedCoffeeId?.let { id ->
            view?.navigateToDetail(id)
        }
    }

    override fun onDestroy() {
        view = null
    }
}