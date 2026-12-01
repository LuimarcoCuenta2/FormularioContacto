package com.example.formulariocontacto

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ConfirmacionActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_confirmacion)

        val nombre = intent.getStringExtra(MainActivity.EXTRA_NOMBRE).orEmpty()
        val fecha = intent.getStringExtra(MainActivity.EXTRA_FECHA).orEmpty()
        val telefono = intent.getStringExtra(MainActivity.EXTRA_TELEFONO).orEmpty()
        val email = intent.getStringExtra(MainActivity.EXTRA_EMAIL).orEmpty()
        val descripcion = intent.getStringExtra(MainActivity.EXTRA_DESCRIPCION).orEmpty()

        findViewById<TextView>(R.id.tvNombre).text = nombre
        findViewById<TextView>(R.id.tvFecha).text = fecha
        findViewById<TextView>(R.id.tvTelefono).text = telefono
        findViewById<TextView>(R.id.tvEmail).text = email
        findViewById<TextView>(R.id.tvDescripcion).text = descripcion

        findViewById<Button>(R.id.btnEditar).setOnClickListener {
            setResult(RESULT_OK, Intent().apply {
                putExtra(MainActivity.EXTRA_NOMBRE, nombre)
                putExtra(MainActivity.EXTRA_FECHA, fecha)
                putExtra(MainActivity.EXTRA_TELEFONO, telefono)
                putExtra(MainActivity.EXTRA_EMAIL, email)
                putExtra(MainActivity.EXTRA_DESCRIPCION, descripcion)
            })
            finish()
        }
    }
}
