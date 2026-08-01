package com.example.inet

import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.inet.util.WindowInsetsHelper
import com.google.android.material.button.MaterialButton

class TvRemoteActivity : AppCompatActivity() {

    private var volume = 15
    private var channel = 5
    private var isPowerOn = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_tv_remote)

        val scrollView = findViewById<View>(R.id.root)
        val contentRoot = findViewById<View>(R.id.contentRoot)
        WindowInsetsHelper.applyScrollInsets(scrollView, contentRoot)

        val tvVolume = findViewById<TextView>(R.id.tvVolume)
        val tvChannel = findViewById<TextView>(R.id.tvChannel)
        val tvStatus = findViewById<TextView>(R.id.tvRemoteStatus)

        findViewById<ImageButton>(R.id.btnBack).setOnClickListener { finish() }

        findViewById<ImageButton>(R.id.btnPower).setOnClickListener {
            isPowerOn = !isPowerOn
            tvStatus.text = if (isPowerOn) {
                getString(R.string.tv_remote_connected)
            } else {
                getString(R.string.tv_remote_off)
            }
            showFeedback(getString(if (isPowerOn) R.string.tv_power_on else R.string.tv_power_off))
        }

        findViewById<ImageButton>(R.id.btnVolumeUp).setOnClickListener {
            if (!isPowerOn) return@setOnClickListener
            if (volume < 100) volume++
            tvVolume.text = volume.toString()
            showFeedback(getString(R.string.volume_value, volume))
        }

        findViewById<ImageButton>(R.id.btnVolumeDown).setOnClickListener {
            if (!isPowerOn) return@setOnClickListener
            if (volume > 0) volume--
            tvVolume.text = volume.toString()
            showFeedback(getString(R.string.volume_value, volume))
        }

        findViewById<ImageButton>(R.id.btnChannelUp).setOnClickListener {
            if (!isPowerOn) return@setOnClickListener
            channel++
            tvChannel.text = channel.toString()
            showFeedback(getString(R.string.channel_value, channel))
        }

        findViewById<ImageButton>(R.id.btnChannelDown).setOnClickListener {
            if (!isPowerOn) return@setOnClickListener
            if (channel > 1) channel--
            tvChannel.text = channel.toString()
            showFeedback(getString(R.string.channel_value, channel))
        }

        val dpadButtons = mapOf(
            R.id.btnDpadUp to R.string.dpad_up,
            R.id.btnDpadDown to R.string.dpad_down,
            R.id.btnDpadLeft to R.string.dpad_left,
            R.id.btnDpadRight to R.string.dpad_right,
        )
        dpadButtons.forEach { (id, stringRes) ->
            findViewById<ImageButton>(id).setOnClickListener {
                if (!isPowerOn) return@setOnClickListener
                showFeedback(getString(stringRes))
            }
        }

        findViewById<MaterialButton>(R.id.btnDpadOk).setOnClickListener {
            if (!isPowerOn) return@setOnClickListener
            showFeedback(getString(R.string.ok))
        }

        findViewById<MaterialButton>(R.id.btnHome).setOnClickListener {
            if (!isPowerOn) return@setOnClickListener
            showFeedback(getString(R.string.home))
        }

        findViewById<MaterialButton>(R.id.btnTvBack).setOnClickListener {
            if (!isPowerOn) return@setOnClickListener
            showFeedback(getString(R.string.back_btn))
        }

        findViewById<MaterialButton>(R.id.btnMenu).setOnClickListener {
            if (!isPowerOn) return@setOnClickListener
            showFeedback(getString(R.string.menu))
        }

        val numPadIds = listOf(
            R.id.btnNum0, R.id.btnNum1, R.id.btnNum2, R.id.btnNum3, R.id.btnNum4,
            R.id.btnNum5, R.id.btnNum6, R.id.btnNum7, R.id.btnNum8, R.id.btnNum9,
        )
        numPadIds.forEach { id ->
            findViewById<MaterialButton>(id).setOnClickListener { button ->
                if (!isPowerOn) return@setOnClickListener
                showFeedback(getString(R.string.number_pressed, (button as MaterialButton).text))
            }
        }

        findViewById<MaterialButton>(R.id.btnNumBack).setOnClickListener {
            if (!isPowerOn) return@setOnClickListener
            showFeedback(getString(R.string.back_btn))
        }

        tvVolume.text = volume.toString()
        tvChannel.text = channel.toString()
    }

    private fun showFeedback(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
