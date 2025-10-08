package com.example.oving3

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText

class AddFriendActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_friend)

        val nameInput: EditText = findViewById(R.id.nameInput)
        val birthdateInput: EditText = findViewById(R.id.birthdateInput)
        val saveButton: Button = findViewById(R.id.saveButton)

        saveButton.setOnClickListener {
            val resultIntent = Intent()
            resultIntent.putExtra("name", nameInput.text.toString())
            resultIntent.putExtra("birthdate", birthdateInput.text.toString())
            setResult(Activity.RESULT_OK, resultIntent)
            finish()
        }
    }
}
