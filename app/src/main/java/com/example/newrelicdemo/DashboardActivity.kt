package com.example.newrelicdemo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class DashboardActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
         super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        val username = intent.getStringExtra("username")
        findViewById<TextView>(R.id.welcomeText).text = "Welcome, $username"

        // ✅ Valid Action: Save Settings
        findViewById<Button>(R.id.saveSettingsButton).setOnClickListener {
            Toast.makeText(this, "Settings saved successfully", Toast.LENGTH_SHORT).show()
        }

        // ✅ Valid Action: Log out
        findViewById<Button>(R.id.logoutButton).setOnClickListener {
            Toast.makeText(this, "Logged out", Toast.LENGTH_SHORT).show()
            // When logging out, you might want to navigate back to the login screen
            val intent = Intent(this, LoginActivity::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(intent)
            finish()
        }

        // ✅ Valid Action: View Help
        findViewById<Button>(R.id.helpButton).setOnClickListener {
            Toast.makeText(this, "Help section coming soon!", Toast.LENGTH_SHORT).show()
        }

        // 🧨 Crash 1: ClassCastException
        findViewById<Button>(R.id.classCastCrashButton).setOnClickListener {
            val button = findViewById<TextView>(R.id.classCastCrashButton) as Button
        }

        // 🧨 Crash 2: NumberFormatException
        findViewById<Button>(R.id.numberFormatCrashButton).setOnClickListener {
            val number = "abc"
            val parsed = number.toInt()
        }

        // 🧨 Crash 3: FileNotFoundException
        findViewById<Button>(R.id.fileCrashButton).setOnClickListener {
            //val inputStream = FileInputStream("/invalid/path/file.txt")
            throw IllegalArgumentException("Invalid file path")
        }


    }
}