package com.example.task7_database

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        const val DATABASE_NAME    = "CognifyzDB"
        const val DATABASE_VERSION = 1
        const val TABLE_NAME       = "users"
        const val COL_ID           = "id"
        const val COL_NAME         = "name"
        const val COL_EMAIL        = "email"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createTable = """
            CREATE TABLE $TABLE_NAME (
                $COL_ID    INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_NAME  TEXT NOT NULL,
                $COL_EMAIL TEXT NOT NULL
            )
        """.trimIndent()
        db.execSQL(createTable)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_NAME")
        onCreate(db)
    }

    fun insertUser(name: String, email: String): Long {
        val values = ContentValues().apply {
            put(COL_NAME, name)
            put(COL_EMAIL, email)
        }
        return writableDatabase.insert(TABLE_NAME, null, values)
    }

    fun getAllUsers(): List<String> {
        val users = mutableListOf<String>()
        val cursor = readableDatabase.query(
            TABLE_NAME, null, null, null, null, null, "$COL_ID DESC"
        )
        cursor.use {
            while (it.moveToNext()) {
                val name  = it.getString(it.getColumnIndexOrThrow(COL_NAME))
                val email = it.getString(it.getColumnIndexOrThrow(COL_EMAIL))
                users.add("$name — $email")
            }
        }
        return users
    }

    fun deleteAllUsers(): Int {
        return writableDatabase.delete(TABLE_NAME, null, null)
    }
}