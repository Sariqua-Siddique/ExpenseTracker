package com.example.expensetracker

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class Expense_Activity  : AppCompatActivity() {
    lateinit var food:View;
    lateinit var travel:View;
    lateinit var entertainment:View;
    lateinit var study: View;
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_expense)
        food=findViewById(R.id.food)
        travel=findViewById(R.id.trv)
        entertainment=findViewById(R.id.entainment)
        study=findViewById(R.id.std)

    }
}