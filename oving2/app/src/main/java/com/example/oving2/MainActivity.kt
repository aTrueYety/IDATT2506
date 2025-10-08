package com.example.oving2

import android.os.Bundle
import android.app.Activity
import android.content.Intent
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val randomButton = findViewById<Button>(R.id.randomNumberButton)
        randomButton.setOnClickListener {
            val intent = Intent("com.example.oving2.createRandomNumber")
            intent.putExtra("MAX_VALUE", 500)
            startActivityForResult(intent, 0)
        }

        val addButton = findViewById<Button>(R.id.btnAdd)
        val multiplyButton = findViewById<Button>(R.id.btnMultiply)
        val number1 = findViewById<TextView>(R.id.number1)
        val number2 = findViewById<TextView>(R.id.number2)

        addButton.setOnClickListener { eval(number1.text.toString().toInt() + number2.text.toString().toInt()) }
        multiplyButton.setOnClickListener { eval(number1.text.toString().toInt() * number2.text.toString().toInt()) }
    }

    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?,
    ) {
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode != RESULT_OK || data == null) {
            Toast.makeText(this, "Noe gikk galt", Toast.LENGTH_LONG).show()
            return
        }
        val value = data.getIntExtra("random_value", -1)
        Log.w("yo", value.toString())
        when (requestCode) {
            0 -> {
                findViewById<TextView>(R.id.myText)
                    .setText(getString(R.string.random_val, value))
                Toast.makeText(this, getString(R.string.random_val, value), Toast.LENGTH_LONG).show()
            }
            1 -> findViewById<TextView>(R.id.number1).text = value.toString()
            2 -> findViewById<TextView>(R.id.number2).text = value.toString()
            else -> Toast.makeText(this, "Noe annet gikk galt", Toast.LENGTH_LONG).show()
        }
    }

    fun eval(correct: Int) {
        val answer = findViewById<EditText>(R.id.editAnswer).text.toString().toInt()
        if (answer == correct) {
            Toast.makeText(this, getString(R.string.riktig), Toast.LENGTH_LONG).show()
        } else {
            Toast.makeText(this, getString(R.string.feil) + " " + correct, Toast.LENGTH_LONG).show()
        }

        val upperLimit = findViewById<EditText>(R.id.editMax).text.toString().toInt()
        val intent = Intent("com.example.oving2.createRandomNumber")
        intent.putExtra("MAX_VALUE", upperLimit)
        startActivityForResult(intent, 1)
        startActivityForResult(intent, 2)
    }

}