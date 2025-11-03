package com.example.aprendeapp.ui.resources

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.aprendeapp.data.model.Resource
import com.example.aprendeapp.data.repository.ResourceRepository
import com.example.aprendeapp.databinding.ItemResourceBinding
import com.example.aprendeapp.ui.resources.ResourceListActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ResourceAdapter(private val context: Context, private val resourceList: List<Resource>) :
    RecyclerView.Adapter<ResourceAdapter.ResourceViewHolder>() {

    inner class ResourceViewHolder(val binding: ItemResourceBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ResourceViewHolder {
        val binding = ItemResourceBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ResourceViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ResourceViewHolder, position: Int) {
        val resource = resourceList[position]
        holder.binding.tvTitle.text = resource.titulo
        holder.binding.tvDescription.text = resource.descripcion
        Glide.with(context).load(resource.imagen).into(holder.binding.imgResource)

        // Click para abrir enlace
        holder.binding.root.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(resource.enlace))
            context.startActivity(intent)
        }

        // Botón Editar
        holder.binding.btnEdit.setOnClickListener {
            val intent = Intent(context, EditResourceActivity::class.java).apply {
                putExtra("RESOURCE_ID", resource.id)
                putExtra("RESOURCE_TITLE", resource.titulo)
                putExtra("RESOURCE_DESCRIPTION", resource.descripcion)
                putExtra("RESOURCE_TYPE", resource.tipo)
                putExtra("RESOURCE_LINK", resource.enlace)
                putExtra("RESOURCE_IMAGE", resource.imagen)
            }
            context.startActivity(intent)
        }

// Botón Eliminar
        holder.binding.btnDelete.setOnClickListener {
            AlertDialog.Builder(context)
                .setTitle("Eliminar recurso")
                .setMessage("¿Deseas eliminar este recurso?")
                .setPositiveButton("Sí") { _, _ ->
                    CoroutineScope(Dispatchers.IO).launch {
                        val response = ResourceRepository().deleteResource(resource.id ?: "")
                        withContext(Dispatchers.Main) {
                            if (response.isSuccessful) {
                                Toast.makeText(context, "Recurso eliminado", Toast.LENGTH_SHORT).show()
                                (context as ResourceListActivity).loadResources()
                            } else {
                                Toast.makeText(context, "Error al eliminar recurso", Toast.LENGTH_SHORT).show()
                            }
                        }
                    }
                }
                .setNegativeButton("No", null)
                .show()
        }



        // Long click para eliminar recurso
        holder.binding.root.setOnLongClickListener {
            AlertDialog.Builder(context)
                .setTitle("Eliminar recurso")
                .setMessage("¿Deseas eliminar este recurso?")
                .setPositiveButton("Sí") { _, _ ->
                    CoroutineScope(Dispatchers.IO).launch {
                        val response = ResourceRepository().deleteResource(resource.id ?: "")

                        withContext(Dispatchers.Main) {
                            if (response.isSuccessful) {
                                Toast.makeText(context, "Recurso eliminado", Toast.LENGTH_SHORT).show()
                                (context as ResourceListActivity).loadResources()
                            } else {
                                Toast.makeText(context, "Error al eliminar recurso", Toast.LENGTH_SHORT).show()
                            }
                        }
                    }
                }
                .setNegativeButton("No", null)
                .show()
            true
        }
    }

    override fun getItemCount(): Int = resourceList.size
}
