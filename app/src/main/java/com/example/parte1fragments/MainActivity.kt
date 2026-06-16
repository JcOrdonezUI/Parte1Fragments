package com.example.parte1fragments

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val spinnerModo = findViewById<Spinner>(R.id.spinnerModo)

        spinnerModo.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {

                val fragmentoSeleccionado: Fragment = if (position == 0) {
                    ListaFragmento()
                } else {
                    GrillaFragmento()
                }


                supportFragmentManager.beginTransaction()
                    .replace(R.id.contenedorFragmento, fragmentoSeleccionado)
                    .commit()
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {

            }
        }
    }
}