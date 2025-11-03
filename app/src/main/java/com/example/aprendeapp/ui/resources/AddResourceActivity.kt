package com.example.aprendeapp.ui.resources

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.aprendeapp.data.model.Resource
import com.example.aprendeapp.data.repository.ResourceRepository
import com.example.aprendeapp.databinding.ActivityAddResourceBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class AddResourceActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddResourceBinding
    private val repository = ResourceRepository()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddResourceBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnAddResource.setOnClickListener {
            val titulo = binding.etTitle.text.toString().trim()
            val descripcion = binding.etDescription.text.toString().trim()
            val tipo = binding.etType.text.toString().trim()
            val enlace = binding.etLink.text.toString().trim()
            val imagen = binding.etImage.text.toString().trim()

            if (titulo.isEmpty() || descripcion.isEmpty() || tipo.isEmpty() || enlace.isEmpty() || imagen.isEmpty()) {
                Toast.makeText(this, "Por favor completa todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val resource = Resource(
                titulo = titulo,
                descripcion = descripcion,
                tipo = tipo,
                enlace = enlace,
                imagen = imagen
            )


            CoroutineScope(Dispatchers.IO).launch {
                val response = repository.addResource(resource)
                withContext(Dispatchers.Main) {
                    if (response.isSuccessful) {
                        Toast.makeText(this@AddResourceActivity, "Recurso agregado", Toast.LENGTH_SHORT).show()
                        finish()
                    } else {
                        Toast.makeText(this@AddResourceActivity, "Error al agregar recurso", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }
}
