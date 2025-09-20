package com.example.lnaguagebooster.db

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import androidx.core.content.contentValuesOf
import com.example.lnaguagebooster.data.Word

class WordDBHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {
    override fun onCreate(db: SQLiteDatabase?) {
        db?.execSQL(SQL_CREATE_QUERY)
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        db?.execSQL(SQL_DROP_QUERY)
        onCreate(db)
    }

    fun insert(word: Word): Boolean {
        try {
            val db = writableDatabase
            val values = ContentValues()
            values.put(DBContract.WordEntity.COLUMN_KEYWORD, word.keyword)
            values.put(DBContract.WordEntity.COLUMN_MEANING, word.meaning)
            values.put(DBContract.WordEntity.COLUMN_STARED, 0)
            db.insert(DBContract.WordEntity.TABLE_NAME, null, values)
            return true
        } catch (e: Exception) {
            return false
        }
    }

    fun getAll(): ArrayList<Word> {
        val words = ArrayList<Word>()
        val db = readableDatabase
        var cursor: Cursor? = null
        try {
            cursor = db.rawQuery("SELECT * FROM ${DBContract.WordEntity.TABLE_NAME}", null)
        } catch (e: Exception) {
            onCreate(db)
            return ArrayList()
        }

        var keyboard = ""
        var meaning = ""
        var stared = false
        if (cursor.moveToFirst()) {
            while (!cursor.isAfterLast) {
                val keyboardIndex = cursor.getColumnIndex(DBContract.WordEntity.COLUMN_KEYWORD)
                if (keyboardIndex >= 0) {
                    keyboard = cursor.getString(keyboardIndex)
                }
                val meaningIndex = cursor.getColumnIndex(DBContract.WordEntity.COLUMN_MEANING)
                if (meaningIndex > 0) {
                    meaning = cursor.getString(meaningIndex)
                }
                val staredIndex = cursor.getColumnIndex(DBContract.WordEntity.COLUMN_STARED)
                if (staredIndex > 0) {
                    stared = cursor.getInt(staredIndex) == 1
                }
                words.add(Word(keyboard, meaning, stared))
                cursor.moveToNext()
            }
        }
        cursor.close()
        return words
    }

    fun update(word: Word): Boolean {
        return try {
            val db = writableDatabase
            val values = ContentValues()
            values.put(DBContract.WordEntity.COLUMN_MEANING, word.meaning)
            values.put(DBContract.WordEntity.COLUMN_STARED, word.stared)
            val where = "${DBContract.WordEntity.COLUMN_KEYWORD} = ?"
            val args = arrayOf(word.keyword)
            //we give update function table name, values that we want to change, where we change it, the args that show which value change
            //now the query is -> update words set meaning = salam, stared = 1, where keyword = 'hello'
            db.update(DBContract.WordEntity.TABLE_NAME, values, where, args)
            true
        } catch (e: Exception) {
            false
        }

    }

    companion object {
        const val DATABASE_NAME = "language_booster.db"
        const val DATABASE_VERSION = 1
        private val SQL_CREATE_QUERY = "CREATE TABLE ${DBContract.WordEntity.TABLE_NAME} " +
                "(${DBContract.WordEntity.COLUMN_KEYWORD} text primary key, " +
                "${DBContract.WordEntity.COLUMN_MEANING} text, " +
                "${DBContract.WordEntity.COLUMN_STARED})"
        private val SQL_DROP_QUERY = "DROP TABLE IF EXISTS ${DBContract.WordEntity.TABLE_NAME}"
    }
}