package com.example.proyecto

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        //declaramos variables con los elementos layout
        val edUsername:EditText = findViewById(R.id.txt_user)
        val edPassword:EditText = findViewById(R.id.txt_passwd)
        val btnLogin: Button = findViewById(R.id.btn_iniciar)
        val txMensaje:TextView = findViewById(R.id.txt_mensaje)

        var defaultUsr = "ga.nercelles@duocuc.cl"
        var defaultPasswd = "admin123"

        //accion sobre boton
        btnLogin.setOnClickListener{
            if(edUsername.text.toString() == defaultUsr &&
                edPassword.text.toString() == defaultPasswd){

                txMensaje.text = "Bienvenidos"

                val nuevaVentana = Intent(this, MainActivity2::class.java)
                startActivity(nuevaVentana)

            }else{
                txMensaje.text = "Error! Usuario/Password Incorrecto"
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}