package com.example.expensetracker

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge

class MainActivity : FooterActivity() {

    lateinit var emi: View
    lateinit var borrow: View
    lateinit var lend: View
    lateinit var rent: View

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        emi = findViewById(R.id.emi)
        borrow = findViewById(R.id.bro)
        lend = findViewById(R.id.lend)
        rent = findViewById(R.id.rent)


        emi.setOnClickListener {
            startActivity(Intent(this, EMI_Activity::class.java))
        }

        borrow.setOnClickListener {
            // Borrow click
        }

        lend.setOnClickListener {
            // Lend click
        }

        rent.setOnClickListener {
            startActivity(Intent(this, Expense_Activity::class.java))
        }

        fotter()
    }
}

