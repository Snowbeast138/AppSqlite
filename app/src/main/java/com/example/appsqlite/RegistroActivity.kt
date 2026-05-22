package com.example.appsqlite

import android.content.ContentValues
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RegistroActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro)

        val etUsuario = findViewById<EditText>(R.id.etNuevoUsuario)
        val etPassword = findViewById<EditText>(R.id.etNuevaPassword)
        val etConfirmar = findViewById<EditText>(R.id.etConfirmarPassword)

        findViewById<Button>(R.id.btnCrearCuenta).setOnClickListener {
            val user = etUsuario.text.toString()
            val pass = etPassword.text.toString()
            val confirm = etConfirmar.text.toString()

            if (user.isNotEmpty() && pass.isNotEmpty() && confirm.isNotEmpty()) {
                if (pass == confirm) {
                    val admin = AdminSQLiteOpenHelper(this, "administracion", null, 1)
                    val bd = admin.writableDatabase

                    // Verificar si el usuario ya existe
                    val fila = bd.rawQuery("SELECT usuario FROM usuarios WHERE usuario = '$user'", null)
                    if (fila.moveToFirst()) {
                        Toast.makeText(this, "El usuario ya existe", Toast.LENGTH_SHORT).show()
                    } else {
                        // Insertar nuevo usuario
                        val registro = ContentValues().apply {
                            put("usuario", user)
                            put("password", pass)
                        }
                        bd.insert("usuarios", null, registro)
                        Toast.makeText(this, "Cuenta creada exitosamente", Toast.LENGTH_SHORT).show()
                        finish() // Cierra esta Activity y vuelve al Login
                    }
                    bd.close()
                } else {
                    Toast.makeText(this, "Las contraseñas no coinciden", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Por favor, llena todos los campos", Toast.LENGTH_SHORT).show()
            }
        }

        findViewById<Button>(R.id.btnVolverLogin).setOnClickListener {
            finish() // Simplemente vuelve a la pantalla anterior
        }
    }
}