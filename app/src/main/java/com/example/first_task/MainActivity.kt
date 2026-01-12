package com.example.first_task

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import android.content.Intent
import android.content.SharedPreferences
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.core.view.WindowInsetsCompat
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class MainActivity : AppCompatActivity() {
    private lateinit var sharedPref: SharedPreferences
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val etName = findViewById<EditText>(R.id.etName)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPhone = findViewById<EditText>(R.id.etPhone)
        val btnSave = findViewById<Button>(R.id.btnSave)
        val btnGet = findViewById<Button>(R.id.btnGet)

        sharedPref = getSharedPreferences("UserData", MODE_PRIVATE)

        btnSave.setOnClickListener {
            val name = etName.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val phone = etPhone.text.toString().trim()

            if (name.isEmpty() || email.isEmpty() || phone.isEmpty()) {
                Toast.makeText(this, "All fields required", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Validation 1: Valid Email
            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                Toast.makeText(this, "Enter valid email", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val gson = Gson()
            val json = sharedPref.getString("user_list", null)
            val type = object : TypeToken<MutableList<User>>() {}.type

            val userList: MutableList<User> =
                if (json == null) mutableListOf()
                else gson.fromJson(json, type)

            // Validation 2: Unique email
            if (userList.any { it.email.equals(email, true) }) {
                Toast.makeText(this, "Email already exists", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            userList.add(User(name, email, phone))
            sharedPref.edit()
                .putString("user_list", gson.toJson(userList))
                .apply()

            Toast.makeText(this, "User Saved", Toast.LENGTH_SHORT).show()
            etName.text.clear()
            etEmail.text.clear()
            etPhone.text.clear()
        }

        btnGet.setOnClickListener {
            startActivity(Intent(this, DisplayActivity::class.java))
        }
    }
}