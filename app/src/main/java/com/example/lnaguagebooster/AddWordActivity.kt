package com.example.lnaguagebooster

import android.os.Bundle
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.lnaguagebooster.data.Word
import com.example.lnaguagebooster.db.WordDBHelper
import soup.neumorphism.NeumorphButton

class AddWordActivity : AppCompatActivity() {
    private lateinit var keyword: EditText
    private lateinit var meaning: EditText
    private lateinit var btnAdd: NeumorphButton
    private lateinit var wordDBHelper: WordDBHelper
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_word)
        init()
    }

    fun init() {
        bindViews()
        wordDBHelper = WordDBHelper(this)
        btnAdd.setOnClickListener {
            if (keyword.text.isEmpty()) {
                Toast.makeText(this, "Please enter keyword", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (meaning.text.isEmpty()) {
                Toast.makeText(this, "Please enter meaning", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val word = Word(keyword.text.toString(), meaning.text.toString(), false)
            val result = wordDBHelper.insert(word)
            if (result) {
                Toast.makeText(this, "New word added successfully", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Error on adding new word", Toast.LENGTH_SHORT).show()
            }
        }

    }

    fun bindViews() {
        keyword = findViewById(R.id.keyword)
        meaning = findViewById(R.id.meaning)
        btnAdd = findViewById(R.id.btn_add)
    }
}