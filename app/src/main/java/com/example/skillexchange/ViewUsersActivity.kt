package com.example.skillexchange

import android.app.Activity
import android.os.Bundle
import android.widget.TextView
import com.google.firebase.firestore.FirebaseFirestore

class ViewUsersActivity : Activity() {

    lateinit var tvUsers: TextView

    val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_view_users)

        tvUsers = findViewById(R.id.tvUsers)

        db.collection("users")
            .get()
            .addOnSuccessListener { result ->

                var data = "Saved Users\n\n"

                for (document in result) {

                    val name = document.getString("name")
                    val skill = document.getString("skill")
                    val trustScore = document.getLong("trustScore")

                    data += "Name: $name\n"
                    data += "Skill: $skill\n"
                    data += "Trust Score: $trustScore\n\n"
                }

                tvUsers.text = data
            }
    }
}