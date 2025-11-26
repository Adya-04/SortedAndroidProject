package com.example.gdgoncampus

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContentView(R.layout.activity_home)

        val name = intent.getStringExtra("name_key") ?: "Guest"
        val view = findViewById<TextView>(R.id.view)

        view.text = "Hello! $name"

        val image = findViewById<ImageView>(R.id.image)

        val fadeIn = android.view.animation.AnimationUtils.loadAnimation(this, R.anim.fade_in)
        image.startAnimation(fadeIn)

    }
}