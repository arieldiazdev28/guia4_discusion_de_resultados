package com.example.guia4_discusion_de_resultados

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContract
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {
    private lateinit var btnIniciarGrabacion: Button
    private lateinit var tvEstado: TextView

    private val requestPermission = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) {
        estaAprobado: Boolean ->
        if (estaAprobado) {
            configurarInterfazConPermiso()
        } else {
            configurarInterfazSinPermiso()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnIniciarGrabacion = findViewById(R.id.btnIniciarGrabacion)
        tvEstado = findViewById(R.id.tvEstado)

        comprobarPermisoInicial()

        btnIniciarGrabacion.setOnClickListener {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED) {
                tvEstado.text = "Grabando"
            } else {
                requestPermission.launch(Manifest.permission.RECORD_AUDIO)
            }
        }
    }

    private fun comprobarPermisoInicial() {
        when {
            ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED -> {
                configurarInterfazConPermiso()
            }
            else -> {
                // Solicitar permiso al iniciar
                requestPermission.launch(Manifest.permission.RECORD_AUDIO)
            }
        }
    }

    private fun configurarInterfazConPermiso() {
        btnIniciarGrabacion.visibility = View.VISIBLE
        btnIniciarGrabacion.isEnabled = true
        tvEstado.text = "Esperando para grabar"
    }

    private fun configurarInterfazSinPermiso() {
        btnIniciarGrabacion.isEnabled = false
        btnIniciarGrabacion.visibility = View.GONE
        tvEstado.text = "Permiso denegado"
    }
}