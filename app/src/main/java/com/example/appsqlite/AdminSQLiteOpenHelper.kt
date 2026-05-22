package com.example.appsqlite

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class AdminSQLiteOpenHelper(context: Context, name: String, factory: SQLiteDatabase.CursorFactory?, version: Int) : SQLiteOpenHelper(context, name, factory, version) {

    override fun onCreate(db: SQLiteDatabase) {
        // Tabla Parques (5 atributos)
        db.execSQL("CREATE TABLE parques(codigo INTEGER PRIMARY KEY, nombre TEXT, ubicacion TEXT, extension REAL, tiene_lago INTEGER)")

        // Tabla Guardabosques (5 atributos)
        db.execSQL("CREATE TABLE guardabosques(id_empleado INTEGER PRIMARY KEY, nombre TEXT, edad INTEGER, zona_asignada TEXT, turno TEXT)")

        db.execSQL("CREATE TABLE usuarios(usuario TEXT PRIMARY KEY, password TEXT)")
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        // Lógica de actualización si es necesaria
    }
}