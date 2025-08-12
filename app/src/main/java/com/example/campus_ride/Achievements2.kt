package com.example.campus_ride

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Achievements2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        window.statusBarColor = ContextCompat.getColor(this, R.color.App_Blue)
        setContentView(R.layout.activity_achievements2)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.Achievements2)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val HomeTabA: ImageView = findViewById(R.id.HomeTabA2)
        HomeTabA.setOnClickListener{
            val intent = Intent(this, HomePage::class.java);
            startActivity(intent);
        }

        val deductionTab: ImageButton = findViewById(R.id.deductionTabA3)
        deductionTab.setOnClickListener{
            val intent = Intent(this, Deductions::class.java);
            startActivity(intent);
        }

        val Notificationtab: ImageButton = findViewById(R.id.NotificationtabA3)
        Notificationtab.setOnClickListener{
            val intent = Intent(this, Notification::class.java);
            startActivity(intent);
        }

        val backBtnA2: ImageView = findViewById(R.id.backBtnA2)
        backBtnA2.setOnClickListener{
            val intent = Intent(this, Achievements1::class.java);
            startActivity(intent);
        }

        val NextBtn: ImageView = findViewById(R.id.NextBtnA)
        NextBtn.setOnClickListener{
            val intent = Intent(this, Achievements3::class.java);
            startActivity(intent);
        }
    }
}