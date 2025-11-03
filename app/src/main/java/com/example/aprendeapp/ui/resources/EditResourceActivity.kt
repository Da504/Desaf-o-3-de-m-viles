package com.example.aprendeapp.ui.resources

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.aprendeapp.data.model.Resource
import com.example.aprendeapp.data.repository.ResourceRepository
import com.example.aprendeapp.databinding.ActivityEditResourceBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class EditResourceActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEditResourceBinding
    private val repository = ResourceRepository()
    private var resourceId: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEditResourceBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Obtener recurso enviado desde ResourceListActivity
        resourceId = intent.getStringExtra("RESOURCE_ID")
        val titulo = intent.getStringExtra("RESOURCE_TITLE")
        val descripcion = intent.getStringExtra("RESOURCE_DESCRIPTION")
        val tipo = intent.getStringExtra("RESOURCE_TYPE")
        val enlace = intent.getStringExtra("RESOURCE_LINK")
        val imagen = intent.getStringExtra("RESOURCE_IMAGE")

        // Prellenar campos
        binding.etTitle.setText(titulo)
        binding.etDescription.setText(descripcion)
        binding.etType.setText(tipo)
        binding.etLink.setText(enlace)
        binding.etImage.setText(imagen)

        binding.btnUpdateResource.setOnClickListener {
            val updatedResource = Resource(
                id = resourceId ?: "",
                titulo = binding.etTitle.text.toString().trim(),
                descripcion = binding.etDescription.text.toString().trim(),
                tipo = binding.etType.text.toString().trim(),
                enlace = binding.etLink.text.toString().trim(),
                imagen = binding.etImage.text.toString().trim()
            )

            if (updatedResource.titulo.isEmpty() || updatedResource.descripcion.isEmpty() ||
                updatedResource.tipo.isEmpty() || updatedResource.enlace.isEmpty() || updatedResource.imagen.isEmpty()) {
                Toast.makeText(this, "Por favor completa todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            CoroutineScope(Dispatchers.IO).launch {
                val response = repository.updateResource(resourceId!!, updatedResource)
                withContext(Dispatchers.Main) {
                    if (response.isSuccessful) {
                        Toast.makeText(this@EditResourceActivity, "Recurso actualizado", Toast.LENGTH_SHORT).show()
                        finish()
                    } else {
                        Toast.makeText(this@EditResourceActivity, "Error al actualizar recurso", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }
}
