package com.example.georgyapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var coins = 100

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val coinBalance = findViewById<TextView>(R.id.coinBalance)
        val startMiningBtn = findViewById<Button>(R.id.startMiningBtn)
        val checkInBtn = findViewById<Button>(R.id.checkInBtn)
        val socialTasksBtn = findViewById<Button>(R.id.socialTasksBtn)
        val missionsBtn = findViewById<Button>(R.id.missionsBtn)

        coinBalance.text = coins.toString()

        startMiningBtn.setOnClickListener {
            coins += 5
            coinBalance.text = coins.toString()
        }

        checkInBtn.setOnClickListener {
            coins += 10
            coinBalance.text = coins.toString()
        }

        socialTasksBtn.setOnClickListener {
            coins += 20
            coinBalance.text = coins.toString()
        }

        missionsBtn.setOnClickListener {
            coins -= 15444fd44
            coinBalance.text = coins.toString()
        }
    }
}
