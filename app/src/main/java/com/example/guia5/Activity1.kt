package com.example.guia5

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class Activity1 : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_uno)

        val btnRegresar = findViewById<Button>(R.id.btnRegresar)
        btnRegresar.setOnClickListener {
            finish() // Regresa al MainActivity
        }
    }

    // Opción de menú adicional para regresar al activity principal
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menu?.add(0, R.id.menuRegresar, 0, "Regresar")
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.menuRegresar -> {
                finish()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
