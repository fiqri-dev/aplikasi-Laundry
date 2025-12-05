package com.example.fiqrilaundryapp.views.dashboard

import DashboardFragment
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.fiqrilaundryapp.R

class DashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        val username = intent.getStringExtra("username") ?: "User"
        val txtWelcome = findViewById<TextView>(R.id.txtWelcome)
        txtWelcome.text = "Selamat datang, $username"

        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, DashboardFragment())
            .commit()
    }
}
