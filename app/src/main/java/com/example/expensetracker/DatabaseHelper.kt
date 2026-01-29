package com.example.expensetracker

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        const val DATABASE_NAME = "expense_tracker.db"
        const val DATABASE_VERSION = 1

        // Table name
        const val TABLE_EMI = "EMI"

        // Columns
        const val EMI_ID = "id"
        const val EMI_NAME = "name"
        const val EMI_Total_AMOUNT = "totalAmount"
        const val EMI_DATE = "date"
        const val EMI_TENURE = "Tenure"
        const val EMI_PAID_MONTHS = "paid_month"
        const val EMI_LEFT_MONTHS = "left_month"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createTableQuery = """
            CREATE TABLE $TABLE_EMI (
                $EMI_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $EMI_NAME VARCHAR,
                $EMI_DATE VARCHAR,
                $EMI_TENURE VARCHAR,
                $EMI_PAID_MONTHS VARCHAR,
                $EMI_LEFT_MONTHS VARCHAR
            )
        """.trimIndent()

        db.execSQL(createTableQuery)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_EMI")
        onCreate(db)
    }

    fun insertEmi(name: String, date: String, tenure: String, paidMonths: String, leftMonths: String
    ): Boolean {
        val db = this.writableDatabase
        val values = ContentValues()
        values.put(EMI_NAME, name)
        values.put(EMI_DATE, date)
        values.put(EMI_TENURE, tenure)
        values.put(EMI_PAID_MONTHS, paidMonths)
        values.put(EMI_LEFT_MONTHS, leftMonths)

        val result = db.insert(TABLE_EMI, null, values)
        db.close()

        return result != -1L
    }

}
