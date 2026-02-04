package com.example.eticketapp.ui.auth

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

        setContentView(R.layout.activity_register) // WAJIB INI

        val edtUsername = findViewById<EditText>(R.id.edtUsername)
        val edtPassword = findViewById<EditText>(R.id.edtPassword)
        val btnRegister = findViewById<Button>(R.id.btnRegister)

        val db = AppDatabase.getInstance(this)

        btnRegister.setOnClickListener {
            lifecycleScope.launch {
                val user = UserEntity(
                    username = edtUsername.text.toString(),
                    password = edtPassword.text.toString(),
                    role = "user" // default user
                )

                db.userDao().insertUser(user)
                Toast.makeText(
                    this@RegisterActivity,
                    "Register berhasil",
                    Toast.LENGTH_SHORT
                ).show()
                finish()
            }
        }
    }
}
