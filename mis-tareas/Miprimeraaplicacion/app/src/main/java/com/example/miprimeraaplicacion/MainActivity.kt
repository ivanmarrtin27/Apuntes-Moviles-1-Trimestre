package com.example.miprimeraaplicacion

import android.database.DatabaseUtils
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.miprimeraaplicacion.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    //private lateinit var textView: TextView
    //private lateinit var button: Button

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        //setContentView(R.layout.activity_main)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //textView = findViewById(R.id.textView)
        //button = findViewById(R.id.button)

        binding.textView.text = "Bienvenido a la aplicación!"

        binding.button.setOnClickListener {
            binding.textView.text = "Botón pulsado!"
            binding.textView.setTextColor(Color.GREEN)
        }

    }
}