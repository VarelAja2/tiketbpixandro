package com.example.eticketapp.ui.auth

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.eticketapp.R
import com.example.eticketapp.data.database.AppDatabase
import com.example.eticketapp.data.entity.UserEntity
import kotlinx.coroutines.launch

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val edtUsername = findViewById<EditText>(R.id.edtUsername)
        val edtPassword = findViewById<EditText>(R.id.edtPassword)
        val btnRegister = findViewById<Button>(R.id.btnRegister)
        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val txtLogin = findViewById<TextView>(R.id.txtLogin)

        val db = AppDatabase.getInstance(this)

        // Tombol BACK
        btnBack.setOnClickListener {
            finish()
        }

        // LINK KE LOGIN
        txtLogin.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }

        btnRegister.setOnClickListener {

            if (edtUsername.text.isEmpty() || edtPassword.text.isEmpty()) {
                Toast.makeText(this, "Isi semua field", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch {

                val user = UserEntity(
                    username = edtUsername.text.toString(),
                    password = edtPassword.text.toString(),
                    role = "user"
                )

                db.userDao().insertUser(user)

                Toast.makeText(
                    this@RegisterActivity,
                    "Register berhasil",
                    Toast.LENGTH_SHORT
                ).show()

                startActivity(Intent(this@RegisterActivity, LoginActivity::class.java))
                finish()
            }
        }
    }
}
