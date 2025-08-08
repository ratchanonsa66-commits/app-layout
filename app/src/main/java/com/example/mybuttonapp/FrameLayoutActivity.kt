package com.example.mybuttonapp // แก้ไข package name ให้ตรงกับของคุณ

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import com.example.mybuttonapp.R

class FrameLayoutActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_frame)
        title = "FrameLayout"

        val myTextView: TextView = findViewById(R.id.my_text_view)
        val myButton: Button = findViewById(R.id.my_button)
        var clickCount = 0

        myButton.setOnClickListener {
            clickCount++
            myTextView.text = getString(R.string.clicked_text, clickCount)
        }
    }
}
