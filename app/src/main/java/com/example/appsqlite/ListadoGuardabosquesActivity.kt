package com.example.appsqlite

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ListadoGuardabosquesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_listado_guardabosques)

        val lvGuardabosques = findViewById<ListView>(R.id.lvGuardabosques)
        val listaGuardabosques = ArrayList<String>()

        val admin = AdminSQLiteOpenHelper(this, "administracion", null, 1)
        val bd = admin.readableDatabase

        val cursor = bd.rawQuery("SELECT id_empleado, nombre, edad, zona_asignada, turno FROM guardabosques", null)

        if (cursor.moveToFirst()) {
            do {
                val id = cursor.getInt(0)
                val nombre = cursor.getString(1)
                val edad = cursor.getInt(2)
                val zona = cursor.getString(3)
                val turno = cursor.getString(4)

                val infoGuarda = "ID: $id\nNombre: $nombre\nEdad: $edad\nZona: $zona\nTurno: $turno"
                listaGuardabosques.add(infoGuarda)
            } while (cursor.moveToNext())
        } else {
            Toast.makeText(this, "No hay guardabosques registrados", Toast.LENGTH_SHORT).show()
        }

        cursor.close()
        bd.close()

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, listaGuardabosques)
        lvGuardabosques.adapter = adapter
    }
}