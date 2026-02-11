package com.example.eticketapp.ui.auth

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.eticketapp.R
import com.example.eticketapp.data.database.AppDatabase
import com.example.eticketapp.ui.admin.AdminDashboardActivity
import com.example.eticketapp.ui.user.MainUserActivity
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val edtUsername = findViewById<EditText>(R.id.edtUsername)
        val edtPassword = findViewById<EditText>(R.id.edtPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val txtRegister = findViewById<TextView>(R.id.txtRegister)

        val db = AppDatabase.getInstance(this)

        btnLogin.setOnClickListener {

            if (edtUsername.text.isEmpty() || edtPassword.text.isEmpty()) {
                Toast.makeText(this, "Isi username & password", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch {

                val user = db.userDao().login(
                    edtUsername.text.toString(),
                    edtPassword.text.toString()
                )

                if (user != null) {

                    if (user.role == "admin") {
                        startActivity(Intent(this@LoginActivity, AdminDashboardActivity::class.java))
                    } else {
                        startActivity(Intent(this@LoginActivity, MainUserActivity::class.java))
                    }

                    finish()

                } else {
                    Toast.makeText(
                        this@LoginActivity,
                        "Username atau password salah",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }

        txtRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }
}
