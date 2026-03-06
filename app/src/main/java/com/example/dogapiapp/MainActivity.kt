package com.example.dogapiapp

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.dogapiapp.viewmodel.DogViewModel

class MainActivity : AppCompatActivity() {

    // Obtiene el ViewModel usando la extensión de Activity
    private val dogViewModel: DogViewModel by viewModels()

    private lateinit var dogImageView: ImageView
    private lateinit var fetchDogButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicializar vistas
        dogImageView = findViewById(R.id.dogImageView)
        fetchDogButton = findViewById(R.id.fetchDogButton)

        // Observa cambios en dogImage del ViewModel
        dogViewModel.dogImage.observe(this) { response ->
            if (response != null) {
                // Carga la imagen usando Glide
                Glide.with(this)
                    .load(response.imageUrl)
                    .centerCrop()
                    .into(dogImageView)
            } else {
                Toast.makeText(
                    this,
                    "Error al obtener la imagen del perro.",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        // Configura el clic del botón para obtener nueva imagen
        fetchDogButton.setOnClickListener {
            dogViewModel.getRandomDogImage()
        }

        // Llama a la API al iniciar la app
        dogViewModel.getRandomDogImage()
    }
}