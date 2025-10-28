package com.example.newrelicdemo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        findViewById<Button>(R.id.submitButton).setOnClickListener {
            val username = findViewById<EditText>(R.id.usernameInput).text.toString()
            if (username.isEmpty()) {
                throw IllegalArgumentException("Username cannot be empty") // Crash 2
            } else {
                val intent = Intent(this, DashboardActivity::class.java)
                intent.putExtra("username", username)
                startActivity(intent)
                finish()
            }
        }
    }
}
