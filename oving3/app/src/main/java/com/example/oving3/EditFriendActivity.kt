package com.example.oving3

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText

class EditFriendActivity : Activity() {
    private var position: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_friend)

        val nameInput: EditText = findViewById(R.id.nameInput)
        val birthdateInput: EditText = findViewById(R.id.birthdateInput)
        val saveButton: Button = findViewById(R.id.saveButton)

        // Hent verdier fra intent
        nameInput.setText(intent.getStringExtra("name"))
        birthdateInput.setText(intent.getStringExtra("birthdate"))
        position = intent.getIntExtra("position", -1)

        saveButton.setOnClickListener {
            val resultIntent = Intent()
            resultIntent.putExtra("name", nameInput.text.toString())
            resultIntent.putExtra("birthdate", birthdateInput.text.toString())
            resultIntent.putExtra("position", position)
            setResult(Activity.RESULT_OK, resultIntent)
            finish()
        }
    }

}