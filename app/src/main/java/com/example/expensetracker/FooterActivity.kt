package com.example.expensetracker

import android.content.Intent
import android.os.Bundle
import android.os.PersistableBundle
import android.view.View
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

open class FooterActivity : AppCompatActivity() {
    private var home: LinearLayout? = null
    private var about: LinearLayout? = null

    fun fotter(){
        home = findViewById(R.id.home)
        about = findViewById(R.id.about)

        home?.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }
        about?.setOnClickListener {
            startActivity(Intent(this, AboutActivity::class.java))
        }
    }

}