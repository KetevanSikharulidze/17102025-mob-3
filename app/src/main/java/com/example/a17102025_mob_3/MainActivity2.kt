package com.example.a17102025_mob_3

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView

class MainActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)

        val receivedTextTV = findViewById<TextView>(R.id.screen2ReceivedTextTV)
        val numberInputET = findViewById<EditText>(R.id.screen2NumberInputET)
        val confirmBtn = findViewById<Button>(R.id.screen2ConfirmBtn)

        val receivedText = intent.getStringExtra("TEXT")

        receivedTextTV.text = receivedText

        confirmBtn.setOnClickListener {

            val inputNumber = numberInputET.text.toString().toInt()

            val intent = Intent(this, MainActivity3::class.java)

            intent.putExtra("TEXT",receivedText)
            intent.putExtra("NUMBER",inputNumber)

            startActivity(intent)

        }

    }
}