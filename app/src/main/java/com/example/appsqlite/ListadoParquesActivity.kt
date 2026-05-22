package com.example.appsqlite

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ListadoParquesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_listado_parques)

        val lvParques = findViewById<ListView>(R.id.lvParques)
        val listaParques = ArrayList<String>()

        val admin = AdminSQLiteOpenHelper(this, "administracion", null, 1)
        val bd = admin.readableDatabase

        val cursor = bd.rawQuery("SELECT codigo, nombre, ubicacion, extension, tiene_lago FROM parques", null)

        if (cursor.moveToFirst()) {
            do {
                val codigo = cursor.getInt(0)
                val nombre = cursor.getString(1)
                val ubicacion = cursor.getString(2)
                val extension = cursor.getDouble(3)
                val tieneLago = if (cursor.getInt(4) == 1) "Sí" else "No"

                val infoParque = "Código: $codigo\nNombre: $nombre\nUbicación: $ubicacion\nExtensión: $extension km²\nLago: $tieneLago"
                listaParques.add(infoParque)
            } while (cursor.moveToNext())
        } else {
            Toast.makeText(this, "No hay parques registrados", Toast.LENGTH_SHORT).show()
        }

        cursor.close()
        bd.close()

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, listaParques)
        lvParques.adapter = adapter
    }
}