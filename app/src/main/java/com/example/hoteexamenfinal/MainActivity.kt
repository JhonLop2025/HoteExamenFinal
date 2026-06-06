package com.example.hoteexamenfinal

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val numeroHotel = "31358950"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnIndividual = findViewById<Button>(R.id.btnIndividual)
        val btnDoble = findViewById<Button>(R.id.btnDoble)
        val btnSuite = findViewById<Button>(R.id.btnSuite)

        btnIndividual.setOnClickListener {
            mostrarContacto()
        }

        btnDoble.setOnClickListener {
            mostrarContacto()
        }

        btnSuite.setOnClickListener {
            mostrarContacto()
        }
    }

    private fun mostrarContacto() {
        AlertDialog.Builder(this)
            .setTitle("Contacto del Hotel")
            .setMessage(
                "Para reservar una habitación comuníquese al siguiente número:\n\n" +
                        "📞 31358950"
            )
            .setPositiveButton("Aceptar") { dialog, _ ->
                dialog.dismiss()
            }
            .show()
    }
}