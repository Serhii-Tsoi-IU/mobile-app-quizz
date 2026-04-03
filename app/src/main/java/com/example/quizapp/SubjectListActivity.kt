package com.example.quizapp

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import com.example.quizapp.data.QuizRepository

class SubjectListActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_subject_list)

        val listView = findViewById<ListView>(R.id.subjectListView)
        val subjects = QuizRepository.getSubjects().map { it.name }

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            subjects
        )

        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, _ ->
            val selectedSubject = subjects[position]
            val intent = Intent(this, QuizActivity::class.java)
            intent.putExtra("subject", selectedSubject)
            startActivity(intent)
        }
    }
}