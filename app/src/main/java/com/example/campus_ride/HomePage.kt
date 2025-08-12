package com.example.campus_ride

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class HomePage : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        window.statusBarColor = ContextCompat.getColor(this, R.color.App_Blue)
        setContentView(R.layout.activity_home_page)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.Homepage)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val deductTabnavigate: ImageButton = findViewById(R.id.deductionTabA3)
        deductTabnavigate.setOnClickListener{
            val intent = Intent(this, Deductions::class.java);
            startActivity(intent);
        }

        val NotificationTabnavigate: ImageButton = findViewById(R.id.NotificationtabA3)
        NotificationTabnavigate.setOnClickListener{
            val intent = Intent(this, Notification::class.java);
            startActivity(intent);
        }

        val ProfiletabTabnavigate: ImageButton = findViewById(R.id.ProfiletabA3)
        ProfiletabTabnavigate.setOnClickListener{
            val intent = Intent(this, Profile::class.java);
            startActivity(intent);
        }

        val ProfileBtn: ImageView = findViewById(R.id.ProfileHTop)
        ProfileBtn.setOnClickListener{
            val intent = Intent(this, Profile::class.java);
            startActivity(intent);
        }

        val AddPay: ImageView = findViewById(R.id.AddPayH)
        AddPay.setOnClickListener{
            val intent = Intent(this, Payment::class.java);
            startActivity(intent);
        }
    }
}