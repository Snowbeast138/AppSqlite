package com.example.appsqlite

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etUsuario = findViewById<EditText>(R.id.etUsuario)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val cbRecordar = findViewById<CheckBox>(R.id.cbRecordar)
        val btnIngresar = findViewById<Button>(R.id.btnIngresar)
        val btnIrRegistro = findViewById<Button>(R.id.btnIrRegistro)
        val btnSalir = findViewById<Button>(R.id.btnSalir)

        // Cargar preferencias
        val preferences: SharedPreferences = getSharedPreferences("credenciales", Context.MODE_PRIVATE)
        etUsuario.setText(preferences.getString("user", ""))
        etPassword.setText(preferences.getString("pass", ""))
        cbRecordar.isChecked = preferences.getBoolean("recordar", false)

        btnIngresar.setOnClickListener {
            val user = etUsuario.text.toString()
            val pass = etPassword.text.toString()

            if (user.isNotEmpty() && pass.isNotEmpty()) {
                val admin = AdminSQLiteOpenHelper(this, "administracion", null, 1)
                val bd = admin.readableDatabase

                // Buscar el usuario en la base de datos
                val fila = bd.rawQuery("SELECT password FROM usuarios WHERE usuario = '$user'", null)

                if (fila.moveToFirst()) {
                    val dbPass = fila.getString(0)
                    if (pass == dbPass) {
                        // Credenciales correctas
                        val editor = preferences.edit()
                        if (cbRecordar.isChecked) {
                            editor.putString("user", user)
                            editor.putString("pass", pass)
                            editor.putBoolean("recordar", true)
                        } else {
                            editor.clear()
                        }
                        editor.apply()

                        val intent = Intent(this, MenuActivity::class.java)
                        startActivity(intent)
                    } else {
                        Toast.makeText(this, "Contraseña incorrecta", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(this, "El usuario no existe, ¡regístrate!", Toast.LENGTH_SHORT).show()
                }
                bd.close()
            } else {
                Toast.makeText(this, "Ingresa usuario y contraseña", Toast.LENGTH_SHORT).show()
            }
        }

        btnIrRegistro.setOnClickListener {
            startActivity(Intent(this, RegistroActivity::class.java))
        }

        btnSalir.setOnClickListener {
            finishAffinity()
        }
    }
}