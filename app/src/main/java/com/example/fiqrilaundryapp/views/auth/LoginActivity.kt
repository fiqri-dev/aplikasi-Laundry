package com.example.fiqrilaundryapp.views.auth

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.fiqrilaundryapp.R
import com.example.fiqrilaundryapp.views.dashboard.DashboardActivity   // ✅ perbaiki ini

class LoginActivity : AppCompatActivity() {

    private val dummyUsername = "admin@laundry.com"
    private val dummyPassword = "Password@123"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val edtUsername = findViewById<EditText>(R.id.edtUsername)
        val edtPassword = findViewById<EditText>(R.id.edtPassword)
        val txtError = findViewById<TextView>(R.id.txtError)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val txtForgot = findViewById<TextView>(R.id.txtForgotPassword)

        btnLogin.setOnClickListener {
            val user = edtUsername.text.toString().trim()
            val pass = edtPassword.text.toString().trim()

            if (user == dummyUsername && pass == dummyPassword) {
                txtError.visibility = View.GONE
                Toast.makeText(this, "Login berhasil", Toast.LENGTH_SHORT).show()

                val intent = Intent(this, DashboardActivity::class.java)
                intent.putExtra("username", user)
                startActivity(intent)
                finish()
            } else {
                txtError.visibility = View.VISIBLE
                txtError.text = "Username atau password salah"
            }
        }

        txtForgot.setOnClickListener {
            val intent = Intent(this, ForgotPasswordActivity::class.java)
            startActivity(intent)
        }
    }
}

