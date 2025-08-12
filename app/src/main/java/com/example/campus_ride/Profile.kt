package com.example.campus_ride

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Profile : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        window.statusBarColor = ContextCompat.getColor(this, R.color.App_Blue)
        setContentView(R.layout.activity_profile)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.Profile)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val HomeTabnavigate: ImageView = findViewById(R.id.HomeTabA2)
        HomeTabnavigate.setOnClickListener{
            val intent = Intent(this, HomePage::class.java);
            startActivity(intent);
        }

        val deductionTabnavigate: ImageView = findViewById(R.id.deductionTabA3)
        deductionTabnavigate.setOnClickListener{
            val intent = Intent(this, Deductions::class.java);
            startActivity(intent);
        }

        val NotificationtabA3: ImageView = findViewById(R.id.NotificationtabA3)
        NotificationtabA3.setOnClickListener{
            val intent = Intent(this, Notification::class.java);
            startActivity(intent);
        }

        val backBtnD3: ImageView = findViewById(R.id.backBtnD3)
        backBtnD3.setOnClickListener{
            val intent = Intent(this, HomePage::class.java);
            startActivity(intent);
        }


        val AchieveTextBtn: TextView = findViewById(R.id.AchieveTextBtnP)
        AchieveTextBtn.setOnClickListener{
            val intent = Intent(this, Achievements1::class.java);
            startActivity(intent);
        }
    }
}