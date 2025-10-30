package com.micm.micafeteria.detail

interface DetailContract {

    interface View {
        fun displayCoffeeDetails(name: String, description: String, price: String, stock: String)
        fun showStockError(maxStock: Int)
        fun hideStockError()
        fun updateTotal(total: String)
        fun setTotalColor(isError: Boolean)
    }

    interface Presenter {
        fun onViewCreated(coffeeId: Int)
        fun onQuantityChanged(quantityText: String)
        fun onDestroy()
    }
}
