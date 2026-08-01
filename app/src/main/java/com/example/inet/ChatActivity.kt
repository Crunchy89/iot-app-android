package com.example.inet

import android.os.Bundle
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.inet.adapter.ChatMessageAdapter
import com.example.inet.model.ChatMessage
import com.example.inet.util.WindowInsetsHelper

class ChatActivity : AppCompatActivity() {

    private lateinit var adapter: ChatMessageAdapter
    private val messages = mutableListOf<ChatMessage>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_chat)

        window.statusBarColor = getColor(R.color.chat_toolbar)
        WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = false

        WindowInsetsHelper.applyChatInsets(
            findViewById(R.id.root),
            findViewById(R.id.chatToolbar),
            findViewById(R.id.inputBar),
        )

        val rvMessages = findViewById<RecyclerView>(R.id.rvMessages)
        val etMessage = findViewById<EditText>(R.id.etMessage)
        val tvOnlineStatus = findViewById<TextView>(R.id.tvOnlineStatus)

        adapter = ChatMessageAdapter()
        rvMessages.adapter = adapter

        if (savedInstanceState == null) {
            addReceivedMessage(getString(R.string.chat_welcome_hotel))
        }

        findViewById<ImageButton>(R.id.btnBack).setOnClickListener { finish() }
        findViewById<ImageButton>(R.id.btnSend).setOnClickListener {
            sendMessage(etMessage, rvMessages, tvOnlineStatus)
        }
        etMessage.setOnEditorActionListener { _, _, _ ->
            sendMessage(etMessage, rvMessages, tvOnlineStatus)
            true
        }
    }

    private fun sendMessage(
        etMessage: EditText,
        rvMessages: RecyclerView,
        tvOnlineStatus: TextView,
    ) {
        val text = etMessage.text?.toString()?.trim()
        if (text.isNullOrEmpty()) {
            Toast.makeText(this, R.string.chat_empty_message, Toast.LENGTH_SHORT).show()
            return
        }

        addSentMessage(text)
        etMessage.text?.clear()
        scrollToBottom(rvMessages)

        tvOnlineStatus.text = getString(R.string.chat_typing)
        rvMessages.postDelayed({
            if (!isFinishing) {
                addReceivedMessage(getString(R.string.chat_auto_reply))
                tvOnlineStatus.text = getString(R.string.chat_online)
                scrollToBottom(rvMessages)
            }
        }, 1200L)
    }

    private fun addSentMessage(text: String) {
        val message = ChatMessage(text = text, timestamp = System.currentTimeMillis(), isSent = true)
        messages.add(message)
        adapter.addMessage(message)
    }

    private fun addReceivedMessage(text: String) {
        val message = ChatMessage(text = text, timestamp = System.currentTimeMillis(), isSent = false)
        messages.add(message)
        adapter.addMessage(message)
    }

    private fun scrollToBottom(rvMessages: RecyclerView) {
        rvMessages.post {
            val lastIndex = adapter.itemCount - 1
            if (lastIndex >= 0) {
                rvMessages.smoothScrollToPosition(lastIndex)
            }
        }
    }
}
