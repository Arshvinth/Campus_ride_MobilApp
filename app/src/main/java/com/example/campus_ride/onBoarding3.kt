 package com.example.campus_ride

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class onBoarding3 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Change Status Bar Color
        window.statusBarColor = ContextCompat.getColor(this, R.color.Status_bar_L3)

        setContentView(R.layout.activity_on_boarding3)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.Onboarding3)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val continueBtn:Button = findViewById(R.id.onBoard3BtnNxt);
        continueBtn.setOnClickListener{
            val intent = Intent(this, Login::class.java);
            startActivity(intent);
        }
    }
}