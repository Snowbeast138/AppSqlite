package com.example.appsqlite

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.navigation.NavigationView

class MenuActivity : AppCompatActivity(), NavigationView.OnNavigationItemSelectedListener {

    private lateinit var drawerLayout: DrawerLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        drawerLayout = findViewById(R.id.drawer_layout)
        val navView = findViewById<NavigationView>(R.id.nav_view)
        val toolbar = findViewById<Toolbar>(R.id.toolbar)

        // Configurar la Toolbar como ActionBar
        setSupportActionBar(toolbar)

        // Sincronizar el estado del Drawer con el botón de hamburguesa
        val toggle = ActionBarDrawerToggle(
            this, drawerLayout, toolbar,
            R.string.abrir_menu, R.string.cerrar_menu
        )
        drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        // Escuchar los clics del menú
        navView.setNavigationItemSelectedListener(this)
    }

    override fun onNavigationItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.nav_parques -> {
                startActivity(Intent(this, ParquesActivity::class.java))
            }
            R.id.nav_listado_parques -> {
                 startActivity(Intent(this, ListadoParquesActivity::class.java))
            }
            R.id.nav_guardabosques -> {
                 startActivity(Intent(this, GuardabosquesActivity::class.java))
            }
            R.id.nav_listado_guardabosques -> {
                 startActivity(Intent(this, ListadoGuardabosquesActivity::class.java))
            }
            R.id.nav_cerrar_sesion -> {
                val intent = Intent(this, MainActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
            }
        }
        // Cerrar el menú lateral después de hacer clic
        drawerLayout.closeDrawer(GravityCompat.START)
        return true
    }

    // Permitir cerrar el menú lateral con el botón "Atrás" del celular
    override fun onBackPressed() {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START)
        } else {
            super.onBackPressed()
        }
    }
}