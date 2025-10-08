package com.example.oving2

import android.os.Bundle
import android.app.Activity
import android.content.Intent
import android.widget.Toast

class RandomNumberActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        var maxValue = intent.getIntExtra("MAX_VALUE", -1)
        if (maxValue == -1) {
            maxValue = 100
        }

        val value = (0..maxValue).random()
        // Toast.makeText(this, "Random value: $value", Toast.LENGTH_LONG).show()

        val resultsIntent = Intent()
        resultsIntent.putExtra("random_value", value)
        setResult(Activity.RESULT_OK, resultsIntent)

        finish()
    }
}