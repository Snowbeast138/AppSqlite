package com.example.appsqlite

import android.content.ContentValues
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class GuardabosquesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_guardabosques)

        val etId = findViewById<EditText>(R.id.etIdEmpleado)
        val etNombre = findViewById<EditText>(R.id.etNombreGuarda)
        val etEdad = findViewById<EditText>(R.id.etEdad)
        val etZona = findViewById<EditText>(R.id.etZona)
        val spTurno = findViewById<Spinner>(R.id.spTurno)

        // Configurar Spinner
        val opcionesTurno = arrayOf("Mañana", "Tarde", "Noche")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, opcionesTurno)
        spTurno.adapter = adapter

        // REGISTRAR
        findViewById<Button>(R.id.btnRegistrarG).setOnClickListener {
            val admin = AdminSQLiteOpenHelper(this, "administracion", null, 1)
            val bd = admin.writableDatabase
            val registro = ContentValues()

            registro.put("id_empleado", etId.text.toString())
            registro.put("nombre", etNombre.text.toString())
            registro.put("edad", etEdad.text.toString())
            registro.put("zona_asignada", etZona.text.toString())
            registro.put("turno", spTurno.selectedItem.toString())

            bd.insert("guardabosques", null, registro)
            bd.close()

            etId.setText(""); etNombre.setText(""); etEdad.setText(""); etZona.setText(""); spTurno.setSelection(0)
            Toast.makeText(this, "Guardabosques registrado", Toast.LENGTH_SHORT).show()
        }

        // BUSCAR
        findViewById<Button>(R.id.btnBuscarG).setOnClickListener {
            val admin = AdminSQLiteOpenHelper(this, "administracion", null, 1)
            val bd = admin.readableDatabase
            val id = etId.text.toString()

            val fila = bd.rawQuery("SELECT nombre, edad, zona_asignada, turno FROM guardabosques WHERE id_empleado = '$id'", null)
            if (fila.moveToFirst()) {
                etNombre.setText(fila.getString(0))
                etEdad.setText(fila.getString(1))
                etZona.setText(fila.getString(2))
                val turnoStr = fila.getString(3)
                spTurno.setSelection(opcionesTurno.indexOf(turnoStr))
            } else {
                Toast.makeText(this, "No existe un guardabosques con ese ID", Toast.LENGTH_SHORT).show()
            }
            bd.close()
        }

        // EDITAR
        findViewById<Button>(R.id.btnEditarG).setOnClickListener {
            val admin = AdminSQLiteOpenHelper(this, "administracion", null, 1)
            val bd = admin.writableDatabase
            val id = etId.text.toString()
            val registro = ContentValues()

            registro.put("nombre", etNombre.text.toString())
            registro.put("edad", etEdad.text.toString())
            registro.put("zona_asignada", etZona.text.toString())
            registro.put("turno", spTurno.selectedItem.toString())

            val cantidad = bd.update("guardabosques", registro, "id_empleado='$id'", null)
            bd.close()

            if (cantidad == 1) Toast.makeText(this, "Modificado correctamente", Toast.LENGTH_SHORT).show()
            else Toast.makeText(this, "No existe el guardabosques", Toast.LENGTH_SHORT).show()
        }

        // ELIMINAR
        findViewById<Button>(R.id.btnEliminarG).setOnClickListener {
            val admin = AdminSQLiteOpenHelper(this, "administracion", null, 1)
            val bd = admin.writableDatabase
            val id = etId.text.toString()

            val cantidad = bd.delete("guardabosques", "id_empleado='$id'", null)
            bd.close()

            etId.setText(""); etNombre.setText(""); etEdad.setText(""); etZona.setText(""); spTurno.setSelection(0)

            if (cantidad == 1) Toast.makeText(this, "Guardabosques eliminado", Toast.LENGTH_SHORT).show()
            else Toast.makeText(this, "No existe el guardabosques", Toast.LENGTH_SHORT).show()
        }
    }
}