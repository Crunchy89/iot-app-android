package com.example.inet

import android.os.Bundle
import android.widget.ImageButton
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.inet.util.WindowInsetsHelper
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class ChatActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_chat)

        WindowInsetsHelper.applyScrollInsets(
            findViewById(R.id.root),
            findViewById(R.id.contentRoot),
        )

        findViewById<ImageButton>(R.id.btnBack).setOnClickListener { finish() }
        findViewById<MaterialButton>(R.id.btnSend).setOnClickListener {
            val message = findViewById<TextInputEditText>(R.id.etMessage).text?.toString()?.trim()
            if (message.isNullOrEmpty()) {
                Toast.makeText(this, R.string.chat_empty_message, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            Toast.makeText(this, R.string.chat_sent, Toast.LENGTH_SHORT).show()
            findViewById<TextInputEditText>(R.id.etMessage).text?.clear()
        }
    }
}
