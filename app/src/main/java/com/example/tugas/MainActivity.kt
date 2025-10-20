package com.example.tugas

import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.widget.ListView
import android.widget.Spinner

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Spinner
        val itemsSpinner = arrayOf("Senin", "Selasa", "Rabu")
        val spinner = findViewById<Spinner>(R.id.spinner)
        spinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, itemsSpinner)

        // ListView
        val itemsList = arrayOf("Satu", "Dua", "Tiga")
        val listView = findViewById<ListView>(R.id.listView)
        listView.adapter = ArrayAdapter(this, R.layout.item_row, R.id.textItem, itemsList)

        // RecyclerView
        val itemsRecycler = listOf("A", "B", "C", "D")
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = MyAdapter(itemsRecycler)
    }
}