package com.example.skillexchange

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.google.firebase.firestore.FirebaseFirestore

class MainActivity : Activity() {

    lateinit var etName: EditText
    lateinit var etSkill: EditText
    lateinit var btnSave: Button
    lateinit var btnView: Button
    lateinit var btnNeed: Button
    lateinit var btnViewPosts: Button

    val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etName = findViewById(R.id.etName)
        etSkill = findViewById(R.id.etSkill)
        btnSave = findViewById(R.id.btnSave)
        btnView = findViewById(R.id.btnView)
        btnNeed = findViewById(R.id.btnNeed)
        btnViewPosts = findViewById(R.id.btnViewPosts)

        // 🔴 SAVE USER
        btnSave.setOnClickListener {

            val name = etName.text.toString().trim()
            val skill = etSkill.text.toString().trim()

            // ✅ validation check
            if (name.isEmpty() || skill.isEmpty()) {
                Toast.makeText(
                    this,
                    "Please enter Name and Skill",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            // ✅ USER DATA
            val user = hashMapOf(
                "name" to name,
                "skill" to skill,
                "trustScore" to 0
            )

            db.collection("users")
                .add(user)
                .addOnSuccessListener {

                    Toast.makeText(
                        this,
                        "Saved Successfully",
                        Toast.LENGTH_SHORT
                    ).show()

                    // ✅ clear fields
                    etName.setText("")
                    etSkill.setText("")
                }

                .addOnFailureListener {

                    Toast.makeText(
                        this,
                        "Failed to Save Data",
                        Toast.LENGTH_SHORT
                    ).show()
                }
        }

        // 🔴 VIEW USERS
        btnView.setOnClickListener {
            startActivity(Intent(this, ViewUsersActivity::class.java))
        }

        // 🔴 NEED POST SCREEN
        btnNeed.setOnClickListener {
            startActivity(Intent(this, NeedPostActivity::class.java))
        }

        // 🔴 VIEW POSTS SCREEN
        btnViewPosts.setOnClickListener {
            startActivity(Intent(this, ViewPostsActivity::class.java))
        }
    }
}