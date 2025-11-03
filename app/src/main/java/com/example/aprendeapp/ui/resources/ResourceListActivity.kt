package com.example.aprendeapp.ui.resources

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.aprendeapp.data.model.Resource
import com.example.aprendeapp.data.repository.ResourceRepository
import com.example.aprendeapp.databinding.ActivityResourceListBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ResourceListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityResourceListBinding
    private val repository = ResourceRepository()
    private var resourcesList = mutableListOf<Resource>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResourceListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.rvResources.layoutManager = LinearLayoutManager(this)

        // Botón para agregar recurso
        binding.btnAddResource.setOnClickListener {
            startActivity(Intent(this, AddResourceActivity::class.java))
        }

        // Botón de búsqueda
        binding.btnSearch.setOnClickListener {
            val query = binding.etSearch.text.toString().trim()
            if (query.isEmpty()) {
                Toast.makeText(this, "Ingresa un término para buscar", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            CoroutineScope(Dispatchers.IO).launch {
                try {
                    val responseById = repository.searchById(query)
                    val responseByTitle = repository.searchByTitle(query)
                    val responseByType = repository.searchByType(query)

                    val results = mutableSetOf<Resource>()
                    if (responseById.isSuccessful) results.addAll(responseById.body() ?: emptyList())
                    if (responseByTitle.isSuccessful) results.addAll(responseByTitle.body() ?: emptyList())
                    if (responseByType.isSuccessful) results.addAll(responseByType.body() ?: emptyList())

                    withContext(Dispatchers.Main) {
                        if (results.isNotEmpty()) {
                            binding.rvResources.adapter =
                                ResourceAdapter(this@ResourceListActivity, results.toList())
                        } else {
                            Toast.makeText(
                                this@ResourceListActivity,
                                "No se encontraron coincidencias",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
                } catch (e: Exception) {
                    withContext(Dispatchers.Main) {
                        Toast.makeText(
                            this@ResourceListActivity,
                            "Error: ${e.message}",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
            }
        }

        // Cargar recursos al iniciar
        loadResources()
    }

    override fun onResume() {
        super.onResume()
        loadResources()
    }

    fun loadResources() {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val response = repository.getResources()
                if (response.isSuccessful) {
                    val resources = response.body()
                    withContext(Dispatchers.Main) {
                        resourcesList.clear()
                        if (!resources.isNullOrEmpty()) {
                            resourcesList.addAll(resources)
                            binding.rvResources.adapter =
                                ResourceAdapter(this@ResourceListActivity, resourcesList)
                        } else {
                            Toast.makeText(
                                this@ResourceListActivity,
                                "No hay recursos disponibles",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
                } else {
                    withContext(Dispatchers.Main) {
                        Toast.makeText(
                            this@ResourceListActivity,
                            "Error al cargar recursos",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(
                        this@ResourceListActivity,
                        "Error: ${e.message}",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }
}
