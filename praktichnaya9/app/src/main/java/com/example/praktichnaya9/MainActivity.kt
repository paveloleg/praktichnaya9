package com.example.praktichnaya9

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.praktichnaya9.ui.TasksFragment

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.container, TasksFragment())
                .commit()
        }
    }
}