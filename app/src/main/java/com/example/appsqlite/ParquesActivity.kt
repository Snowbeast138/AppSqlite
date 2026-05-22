package com.example.appsqlite

import android.content.ContentValues
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class ParquesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_parques)

        val etCodigo = findViewById<EditText>(R.id.etCodigo)
        val etNombre = findViewById<EditText>(R.id.etNombreParque)
        val etUbicacion = findViewById<EditText>(R.id.etUbicacion)
        val etExtension = findViewById<EditText>(R.id.etExtension)
        val cbLago = findViewById<CheckBox>(R.id.cbLago)

        findViewById<Button>(R.id.btnRegistrar).setOnClickListener {
            val admin = AdminSQLiteOpenHelper(this, "administracion", null, 1)
            val bd = admin.writableDatabase
            val registro = ContentValues().apply {
                put("codigo", etCodigo.text.toString())
                put("nombre", etNombre.text.toString())
                put("ubicacion", etUbicacion.text.toString())
                put("extension", etExtension.text.toString())
                put("tiene_lago", if (cbLago.isChecked) 1 else 0)
            }
            bd.insert("parques", null, registro)
            bd.close()
            etCodigo.text.clear(); etNombre.text.clear(); etUbicacion.text.clear(); etExtension.text.clear(); cbLago.isChecked = false
            Toast.makeText(this, "Parque registrado", Toast.LENGTH_SHORT).show()
        }

        findViewById<Button>(R.id.btnBuscar).setOnClickListener {
            val admin = AdminSQLiteOpenHelper(this, "administracion", null, 1)
            val bd = admin.readableDatabase
            val codigo = etCodigo.text.toString()

            val fila = bd.rawQuery("SELECT nombre, ubicacion, extension, tiene_lago FROM parques WHERE codigo = '$codigo'", null)
            if (fila.moveToFirst()) {
                etNombre.setText(fila.getString(0))
                etUbicacion.setText(fila.getString(1))
                etExtension.setText(fila.getString(2))
                cbLago.isChecked = fila.getInt(3) == 1
            } else {
                Toast.makeText(this, "Parque no encontrado", Toast.LENGTH_SHORT).show()
            }
            bd.close()
        }

        findViewById<Button>(R.id.btnEditar).setOnClickListener {
            val admin = AdminSQLiteOpenHelper(this, "administracion", null, 1)
            val bd = admin.writableDatabase
            val codigo = etCodigo.text.toString()
            val registro = ContentValues().apply {
                put("nombre", etNombre.text.toString())
                put("ubicacion", etUbicacion.text.toString())
                put("extension", etExtension.text.toString())
                put("tiene_lago", if (cbLago.isChecked) 1 else 0)
            }
            val cantidad = bd.update("parques", registro, "codigo='$codigo'", null)
            bd.close()
            if (cantidad == 1) Toast.makeText(this, "Modificado correctamente", Toast.LENGTH_SHORT).show()
            else Toast.makeText(this, "No existe el parque", Toast.LENGTH_SHORT).show()
        }

        findViewById<Button>(R.id.btnEliminar).setOnClickListener {
            val admin = AdminSQLiteOpenHelper(this, "administracion", null, 1)
            val bd = admin.writableDatabase
            val codigo = etCodigo.text.toString()
            val cantidad = bd.delete("parques", "codigo='$codigo'", null)
            bd.close()
            etCodigo.text.clear(); etNombre.text.clear(); etUbicacion.text.clear(); etExtension.text.clear(); cbLago.isChecked = false
            if (cantidad == 1) Toast.makeText(this, "Parque eliminado", Toast.LENGTH_SHORT).show()
            else Toast.makeText(this, "No existe el parque", Toast.LENGTH_SHORT).show()
        }
    }
}