package com.example.skillexchange

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import com.google.firebase.firestore.FirebaseFirestore

class ViewPostsActivity : Activity() {

    lateinit var tvPosts: TextView
    lateinit var etFilter: EditText
    lateinit var btnFilter: Button

    val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_view_posts)

        tvPosts = findViewById(R.id.tvPosts)
        etFilter = findViewById(R.id.etFilter)
        btnFilter = findViewById(R.id.btnFilter)

        btnFilter.setOnClickListener {

            val filterSkill = etFilter.text.toString().trim()

            db.collection("posts")
                .whereEqualTo("skill", filterSkill)
                .get()
                .addOnSuccessListener { result ->

                    var data = "Filtered Posts\n\n"

                    for (document in result) {

                        val need = document.getString("need")
                        val skill = document.getString("skill")

                        data += "Need: $need\n"
                        data += "Skill Required: $skill\n\n"
                    }

                    tvPosts.text = data

                    // 🔥 AUTO INCREASE TRUST SCORE
                    increaseTrustScore(filterSkill)
                }
        }
    }

    private fun increaseTrustScore(skill: String) {

        db.collection("users")
            .whereEqualTo("skill", skill)
            .get()
            .addOnSuccessListener { result ->

                for (document in result) {

                    val currentScore =
                        document.getLong("trustScore") ?: 0

                    val newScore = currentScore + 1

                    db.collection("users")
                        .document(document.id)
                        .update("trustScore", newScore)
                }

                Toast.makeText(
                    this,
                    "Trust Score Updated",
                    Toast.LENGTH_SHORT
                ).show()
            }
    }
}