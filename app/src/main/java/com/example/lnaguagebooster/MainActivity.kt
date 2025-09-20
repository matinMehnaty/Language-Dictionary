package com.example.lnaguagebooster

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.lnaguagebooster.adapters.WordAdapter
import com.example.lnaguagebooster.data.Word
import com.example.lnaguagebooster.db.WordDBHelper
import soup.neumorphism.NeumorphFloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var mainList: RecyclerView
    private lateinit var fab: NeumorphFloatingActionButton
    private var dataList = ArrayList<Word>()
    private lateinit var wordDBHelper: WordDBHelper
    private lateinit var adapter: WordAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        init()
    }

    private fun bindViews() {
        mainList = findViewById(R.id.main_list)
        fab = findViewById(R.id.fab)
    }

    private fun init() {
        bindViews()
        wordDBHelper = WordDBHelper(this)
        dataList.clear()
        dataList.addAll(wordDBHelper.getAll())
        //we make adapter and give it
        adapter = WordAdapter(this, dataList, wordDBHelper)
        mainList.adapter = adapter
        //also we have to set layoutManager for recyclerView
        mainList.layoutManager = LinearLayoutManager(this)
        //mainList.layoutManager = GridLayoutManager(this, 2)
        fab.setOnClickListener {
            startActivity(Intent(this, AddWordActivity::class.java))
        }


    }


    @SuppressLint("NotifyDataSetChanged")
    override fun onResume() {
        super.onResume()
        dataList.clear()
        dataList.addAll(wordDBHelper.getAll())
        adapter.notifyDataSetChanged()
    }
}