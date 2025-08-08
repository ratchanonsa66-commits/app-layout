package com.example.mybuttonapp // แก้ไข package name ให้ตรงกับของคุณ

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import com.example.mybuttonapp.R

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btn_linear).setOnClickListener {
            startActivity(Intent(this, LinearLayoutActivity::class.java))
        }

        findViewById<Button>(R.id.btn_relative).setOnClickListener {
            startActivity(Intent(this, RelativeLayoutActivity::class.java))
        }

        findViewById<Button>(R.id.btn_grid).setOnClickListener {
            startActivity(Intent(this, GridLayoutActivity::class.java))
        }

        findViewById<Button>(R.id.btn_frame).setOnClickListener {
            startActivity(Intent(this, FrameLayoutActivity::class.java))
        }

        findViewById<Button>(R.id.btn_constraint).setOnClickListener {
            startActivity(Intent(this, ConstraintLayoutActivity::class.java))
        }
    }
}
