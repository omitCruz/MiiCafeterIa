package com.micm.micafeteria.main

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import com.micm.micafeteria.R
import com.micm.micafeteria.databinding.ActivityMainBinding
import com.micm.micafeteria.detail.DetailActivity
import com.micm.micafeteria.model.CoffeeRepository

/**
 * Vista (View)
 *
 * Esta Activity solo se encarga de mostrar la UI y delegar las acciones
 * del usuario al Presentador.
 * Implementa la interfaz MainContract.View.
 */
class MainActivity : AppCompatActivity(), MainContract.View {

    private lateinit var binding: ActivityMainBinding
    private lateinit var presenter: MainContract.Presenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Inflar y configurar ViewBinding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Inicializar el Presentador, pasándole esta Vista y el Repositorio
        presenter = MainPresenter(this, CoffeeRepository)

        // Configurar los listeners que notificarán al Presentador
        setupListeners()

        // Notificar al Presentador que la vista está lista
        presenter.onViewCreated()
    }

    private fun setupListeners() {
        // Listener para el botón
        binding.btnVerDetalles.setOnClickListener {
            presenter.onDetailButtonClicked()
        }

        // Listener para el Spinner
        binding.spinnerCoffee.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                presenter.onSpinnerItemSelected(position)
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
                // No es necesario para este caso
            }
        }
    }

    /**
     * Método de la interfaz View.
     * El Presentador lo llama para que mostremos los nombres en el Spinner.
     */
    override fun showCoffeeNames(names: List<String>) {
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, names)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerCoffee.adapter = adapter
    }

    /**
     * Método de la interfaz View.
     * El Presentador lo llama para que naveguemos a la pantalla de detalles.
     */
    override fun navigateToDetail(coffeeId: Int) {
        val intent = Intent(this, DetailActivity::class.java).apply {
            putExtra(DetailActivity.EXTRA_COFFEE_ID, coffeeId)
        }
        startActivity(intent)
    }

    override fun onDestroy() {
        // Notificar al Presentador que la vista se destruye
        presenter.onDestroy()
        super.onDestroy()
    }
}
