package com.example.expensetracker

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.google.android.material.textfield.TextInputEditText

class EMI_Activity : AppCompatActivity() {

    private lateinit var btnAddEmi: CardView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_emi)

        btnAddEmi = findViewById(R.id.btnAddEmi)

        btnAddEmi.setOnClickListener {
            val builder = AlertDialog.Builder(this)
            val inflater = layoutInflater
            val dialogView = inflater.inflate(R.layout.dialoge_add_emi, null)
            builder.setView(dialogView)

            val name = dialogView.findViewById<TextInputEditText>(R.id.etName)
            val totalAmt = dialogView.findViewById<TextInputEditText>(R.id.etTotalAmount)
            val emiAmt = dialogView.findViewById<TextInputEditText>(R.id.etEmiAmount)
            val btnSubmit = dialogView.findViewById<Button>(R.id.btnSubmit)



            val alertDialog = builder.create()

            btnSubmit.setOnClickListener {
                val n = name.text.toString()
                val toAmt=totalAmt.toString()
                val installAmt=emiAmt.toString()

                if (n.isEmpty()) {
                    name.error = "Enter Name"
                    return@setOnClickListener
                }else if(toAmt.isEmpty()){
                    totalAmt.error="Enter totalAmount"
                    return@setOnClickListener
                }else if(installAmt.isEmpty()){
                    emiAmt.error="Enter emiAmount"
                    return@setOnClickListener
                }
                alertDialog.dismiss()
            }

            alertDialog.show()
        }
    }
}
