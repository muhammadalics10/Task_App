package com.example.first_task

import android.content.SharedPreferences
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class DisplayActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_display)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = GridLayoutManager(this, 1)

        val sharedPref = getSharedPreferences("UserData", MODE_PRIVATE)
        val json = sharedPref.getString("user_list", null)

        val type = object : TypeToken<List<User>>() {}.type
        val userList: List<User> =
            if (json == null) emptyList()
            else Gson().fromJson(json, type)

        recyclerView.adapter = UserAdapter(userList)

    }
}