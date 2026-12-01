package com.example.formulariocontacto

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var tilNombre: TextInputLayout
    private lateinit var tilFecha: TextInputLayout
    private lateinit var tilTelefono: TextInputLayout
    private lateinit var tilEmail: TextInputLayout
    private lateinit var tilDescripcion: TextInputLayout

    private lateinit var etNombre: TextInputEditText
    private lateinit var etFecha: TextInputEditText
    private lateinit var etTelefono: TextInputEditText
    private lateinit var etEmail: TextInputEditText
    private lateinit var etDescripcion: TextInputEditText

    private val confirmationLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            result.data?.let { data ->
                etNombre.setText(data.getStringExtra(EXTRA_NOMBRE).orEmpty())
                etFecha.setText(data.getStringExtra(EXTRA_FECHA).orEmpty())
                etTelefono.setText(data.getStringExtra(EXTRA_TELEFONO).orEmpty())
                etEmail.setText(data.getStringExtra(EXTRA_EMAIL).orEmpty())
                etDescripcion.setText(data.getStringExtra(EXTRA_DESCRIPCION).orEmpty())
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        bindViews()
        setupDatePicker()
        findViewById<Button>(R.id.btnSiguiente).setOnClickListener {
            if (validateForm()) openConfirmation()
        }
    }

    private fun bindViews() {
        tilNombre = findViewById(R.id.tilNombre)
        tilFecha = findViewById(R.id.tilFecha)
        tilTelefono = findViewById(R.id.tilTelefono)
        tilEmail = findViewById(R.id.tilEmail)
        tilDescripcion = findViewById(R.id.tilDescripcion)

        etNombre = findViewById(R.id.etNombre)
        etFecha = findViewById(R.id.etFecha)
        etTelefono = findViewById(R.id.etTelefono)
        etEmail = findViewById(R.id.etEmail)
        etDescripcion = findViewById(R.id.etDescripcion)
    }

    private fun setupDatePicker() {
        val openPicker = { showDatePicker() }
        etFecha.setOnClickListener { openPicker() }
        tilFecha.setEndIconOnClickListener { openPicker() }
    }

    private fun showDatePicker() {
        val calendar = Calendar.getInstance()
        val currentText = etFecha.text?.toString().orEmpty()
        if (currentText.isNotBlank()) {
            runCatching {
                val parsed = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).parse(currentText)
                if (parsed != null) calendar.time = parsed
            }
        }

        val dialog = DatePickerDialog(
            this,
            { _, year, month, day ->
                etFecha.setText(String.format(Locale.getDefault(), "%02d/%02d/%04d", day, month + 1, year))
                tilFecha.error = null
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        )
        dialog.datePicker.maxDate = System.currentTimeMillis()
        dialog.show()
    }

    private fun validateForm(): Boolean {
        val nombre = etNombre.text?.toString()?.trim().orEmpty()
        val fecha = etFecha.text?.toString()?.trim().orEmpty()
        val telefono = etTelefono.text?.toString()?.trim().orEmpty()
        val email = etEmail.text?.toString()?.trim().orEmpty()
        val descripcion = etDescripcion.text?.toString()?.trim().orEmpty()

        tilNombre.error = if (nombre.isBlank()) "Ingresa tu nombre completo" else null
        tilFecha.error = if (fecha.isBlank()) "Selecciona tu fecha de nacimiento" else null
        tilTelefono.error = if (telefono.isBlank()) "Ingresa tu teléfono" else null
        tilEmail.error = when {
            email.isBlank() -> "Ingresa tu correo electrónico"
            !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> "Ingresa un correo válido"
            else -> null
        }
        tilDescripcion.error = if (descripcion.isBlank()) "Escribe una descripción" else null

        val valid = listOf(tilNombre, tilFecha, tilTelefono, tilEmail, tilDescripcion)
            .all { it.error == null }
        if (!valid) Toast.makeText(this, "Revisa los campos señalados", Toast.LENGTH_SHORT).show()
        return valid
    }

    private fun openConfirmation() {
        val intent = Intent(this, ConfirmacionActivity::class.java).apply {
            putExtra(EXTRA_NOMBRE, etNombre.text.toString().trim())
            putExtra(EXTRA_FECHA, etFecha.text.toString().trim())
            putExtra(EXTRA_TELEFONO, etTelefono.text.toString().trim())
            putExtra(EXTRA_EMAIL, etEmail.text.toString().trim())
            putExtra(EXTRA_DESCRIPCION, etDescripcion.text.toString().trim())
        }
        confirmationLauncher.launch(intent)
    }

    companion object {
        const val EXTRA_NOMBRE = "com.example.formulariocontacto.NOMBRE"
        const val EXTRA_FECHA = "com.example.formulariocontacto.FECHA"
        const val EXTRA_TELEFONO = "com.example.formulariocontacto.TELEFONO"
        const val EXTRA_EMAIL = "com.example.formulariocontacto.EMAIL"
        const val EXTRA_DESCRIPCION = "com.example.formulariocontacto.DESCRIPCION"
    }
}
