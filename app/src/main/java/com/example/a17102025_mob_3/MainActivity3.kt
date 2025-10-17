package com.example.a17102025_mob_3

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView

class MainActivity3 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main3)

        val receivedText = findViewById<TextView>(R.id.screen3TextInputTV)
        receivedText.text = intent.getStringExtra("TEXT")

        val receivedNumber = findViewById<TextView>(R.id.screen3NumberInputTV)
        //        findViewById<TextView>(R.id.screen3NumberInputTV).text = intent.getIntExtra("NUMBER",0).toString()

        receivedNumber.text = intent.getIntExtra("NUMBER", 0).toString()
        //        receivedNumber.setText(intent.getIntExtra("NUMBER",0).toString())


    }
}