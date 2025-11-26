package com.example.gdgoncampus

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class DetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContentView(R.layout.activity_details)

        val submitBtn = findViewById<Button>(R.id.submit_button)
        val username = findViewById<EditText>(R.id.name)

        submitBtn.setOnClickListener {
            val name = username.text.toString()

            if (name.isEmpty()) {
                Toast.makeText(this, "Name Required", Toast.LENGTH_SHORT).show()
            }

            val intent = Intent(this@DetailsActivity, HomeActivity::class.java)
            intent.putExtra("name_key", name)
            startActivity(intent)

        }
    }
}