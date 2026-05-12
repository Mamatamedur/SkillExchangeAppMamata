package com.example.skillexchange

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.google.firebase.firestore.FirebaseFirestore

class NeedPostActivity : Activity() {

    lateinit var etNeed: EditText
    lateinit var etNeedSkill: EditText
    lateinit var btnPost: Button

    val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_need_post)

        etNeed = findViewById(R.id.etNeed)
        etNeedSkill = findViewById(R.id.etNeedSkill)
        btnPost = findViewById(R.id.btnPost)

        btnPost.setOnClickListener {

            val need = etNeed.text.toString().trim()
            val skill = etNeedSkill.text.toString().trim()

            // check empty input
            if (need.isEmpty() || skill.isEmpty()) {
                Toast.makeText(this, "Please enter Need and Skill", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val post = hashMapOf(
                "need" to need,
                "skill" to skill
            )

            db.collection("posts")
                .add(post)
                .addOnSuccessListener {

                    Toast.makeText(this, "Need Posted Successfully", Toast.LENGTH_SHORT).show()

                    // clear fields
                    etNeed.setText("")
                    etNeedSkill.setText("")
                }
                .addOnFailureListener {
                    Toast.makeText(this, "Failed to Post Need", Toast.LENGTH_SHORT).show()
                }
        }
    }
}