package com.example.peoplelist

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private val peopleList = mutableListOf<Person>()
    private lateinit var adapter: PeopleAdapter
    private var nextId = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val rvPeople = findViewById<RecyclerView>(R.id.rvPeople)
        val btnAddPerson = findViewById<Button>(R.id.btnAddPerson)

        generateInitialPeople()

        adapter = PeopleAdapter(peopleList) { position ->
            if (position in peopleList.indices) {
                val person = peopleList[position]
                Toast.makeText(this, "Выбран: ${person.fullName}", Toast.LENGTH_SHORT).show()
            }
        }

        rvPeople.layoutManager = LinearLayoutManager(this)
        rvPeople.adapter = adapter

        btnAddPerson.setOnClickListener {
            addRandomPerson()
        }
    }

    private fun generateInitialPeople() {
        val firstNames = resources.getStringArray(R.array.first_names)
        val lastNames = resources.getStringArray(R.array.last_names)

        for (i in 1..5) {
            val fn = firstNames[Random.nextInt(firstNames.size)]
            val ln = lastNames[Random.nextInt(lastNames.size)]
            peopleList.add(Person(nextId++, fn, ln))
        }
    }

    private fun addRandomPerson() {
        val firstNames = resources.getStringArray(R.array.first_names)
        val lastNames = resources.getStringArray(R.array.last_names)

        val fn = firstNames[Random.nextInt(firstNames.size)]
        val ln = lastNames[Random.nextInt(lastNames.size)]

        peopleList.add(Person(nextId++, fn, ln))
        adapter.notifyDataSetChanged()
    }
}
