package com.micm.micafeteria.main

interface MainContract {

    interface View {
        fun showCoffeeNames(names: List<String>)
        fun navigateToDetail(coffeeId: Int)
    }

    interface Presenter {
        fun onViewCreated()
        fun onSpinnerItemSelected(position: Int)
        fun onDetailButtonClicked()
        fun onDestroy()
    }
}