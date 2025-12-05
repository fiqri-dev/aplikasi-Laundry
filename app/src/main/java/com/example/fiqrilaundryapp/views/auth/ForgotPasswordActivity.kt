package com.example.fiqrilaundryapp.views.auth

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.fiqrilaundryapp.R

class ForgotPasswordActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forgot_password)

        val edtEmail = findViewById<EditText>(R.id.edtEmailForgot)
        val btnTautkan = findViewById<Button>(R.id.btnTautkan)
        val txtOpenSite = findViewById<TextView>(R.id.txtOpenSite)

        btnTautkan.setOnClickListener {
            val email = edtEmail.text.toString().trim()
            if (email.isEmpty()) {
                Toast.makeText(this, "Email tidak boleh kosong", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(
                    this,
                    "Tautan reset dikirim ke $email (simulasi)",
                    Toast.LENGTH_LONG
                ).show()
            }
        }

        txtOpenSite.setOnClickListener {
            val uri = Uri.parse("https://itts.ac.id")
            val intent = Intent(Intent.ACTION_VIEW, uri)
            startActivity(intent)
        }
    }
}
