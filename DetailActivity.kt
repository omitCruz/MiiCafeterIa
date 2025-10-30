package com.micm.micafeteria.detail

import android.graphics.Color
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.widget.addTextChangedListener
import com.micm.micafeteria.R
import com.micm.micafeteria.databinding.ActivityDetailBinding
import com.micm.micafeteria.model.CoffeeRepository

/**
 * Vista (View)
 *
 * Muestra los detalles del café y delega la lógica de cálculo
 * y validación al Presentador.
 */
class DetailActivity : AppCompatActivity(), DetailContract.View {

    private lateinit var binding: ActivityDetailBinding
    private lateinit var presenter: DetailContract.Presenter

    // Constante para recibir el ID
    companion object {
        const val EXTRA_COFFEE_ID = "EXTRA_COFFEE_ID"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Inicializar Presentador
        presenter = DetailPresenter(this, CoffeeRepository)

        // Obtener el ID enviado desde MainActivity
        val coffeeId = intent.getIntExtra(EXTRA_COFFEE_ID, -1)

        // Configurar listener para el EditText
        binding.etQuantity.addTextChangedListener { text ->
            presenter.onQuantityChanged(text.toString())
        }

        // Notificar al Presentador que la vista está lista y pasar el ID
        presenter.onViewCreated(coffeeId)
    }

    override fun displayCoffeeDetails(name: String, description: String, price: String, stock: String) {
        binding.tvCoffeeName.text = name
        binding.tvCoffeeDescription.text = description
        binding.tvCoffeePrice.text = price
        binding.tvCoffeeStock.text = stock
    }

    override fun showStockError(maxStock: Int) {
        binding.tvStockError.text = "Stock insuficiente. Máximo: $maxStock"
        binding.tvStockError.visibility = View.VISIBLE
    }

    override fun hideStockError() {
        binding.tvStockError.visibility = View.GONE
    }

    override fun updateTotal(total: String) {
        binding.tvTotal.text = "Total a Pagar: $total"
    }

    override fun setTotalColor(isError: Boolean) {
        val color = if (isError) {
            Color.RED
        } else {
            // Usamos el color de texto primario de tu tema
            ContextCompat.getColor(this, android.R.color.tab_indicator_text)
        }
        binding.tvTotal.setTextColor(color)
    }

    override fun onDestroy() {
        presenter.onDestroy()
        super.onDestroy()
    }
}
