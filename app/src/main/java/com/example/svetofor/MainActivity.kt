package com.example.svetofor

import android.graphics.Color
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.LinearLayout

class MainActivity : AppCompatActivity() {

    private lateinit var mainLayout: LinearLayout
    private lateinit var btnRed: Button
    private lateinit var btnYellow: Button
    private lateinit var btnGreen: Button
    private lateinit var checkCancel: CheckBox

    private val originalColor = Color.WHITE

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        mainLayout = findViewById(R.id.mainLayout)
        btnRed = findViewById(R.id.btnRed)
        btnYellow = findViewById(R.id.btnYellow)
        btnGreen = findViewById(R.id.btnGreen)
        checkCancel = findViewById(R.id.checkCancel)

        val savedColor = savedInstanceState?.getInt("background_color")
        if (savedColor != null) {
            mainLayout.setBackgroundColor(savedColor)
        } else {
            mainLayout.setBackgroundColor(originalColor)
        }

        btnRed.setOnClickListener {
            if (checkCancel.isChecked) {
                mainLayout.setBackgroundColor(originalColor)
                checkCancel.isChecked = false
            } else {
                mainLayout.setBackgroundColor(Color.RED)
            }
        }

        btnYellow.setOnClickListener {
            if (checkCancel.isChecked) {
                mainLayout.setBackgroundColor(originalColor)
                checkCancel.isChecked = false
            } else {
                mainLayout.setBackgroundColor(Color.YELLOW)
            }
        }

        btnGreen.setOnClickListener {
            if (checkCancel.isChecked) {
                mainLayout.setBackgroundColor(originalColor)
                checkCancel.isChecked = false
            } else {
                mainLayout.setBackgroundColor(Color.GREEN)
            }
        }

        checkCancel.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                mainLayout.setBackgroundColor(originalColor)
            }
        }
    }
}