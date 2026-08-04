package com.example.inet

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.inet.util.SessionManager
import com.example.inet.util.WindowInsetsHelper
import com.google.android.material.materialswitch.MaterialSwitch

class MainActivity : AppCompatActivity() {

    private var temperature = 19
    private var fanSpeed = 3
    private val lightStates = booleanArrayOf(true, false, false, false)
    private lateinit var roomNumber: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        roomNumber = intent.getStringExtra(EXTRA_ROOM)
            ?: SessionManager(this).roomNumber.ifEmpty { "407" }

        WindowInsetsHelper.applyScrollInsets(
            findViewById(R.id.main),
            findViewById(R.id.contentRoot),
        )

        setupHeader()
        setupAcControls()
        setupLightControls()
        setupMasterSwitches()
        setupNavigation()
        animateEntrance()
    }

    private fun animateEntrance() {
        findViewById<View>(R.id.cardHeader).apply {
            alpha = 0f
            translationY = -30f
            animate().alpha(1f).translationY(0f).setDuration(500).start()
        }
        listOf(
            R.id.layoutTopActions,
            R.id.layoutGuestSupport,
            R.id.cardAc,
            R.id.cardLights,
            R.id.layoutTvAccess,
        ).forEachIndexed { i, id ->
            findViewById<View>(id).apply {
                alpha = 0f
                translationY = 40f
                animate().alpha(1f).translationY(0f).setDuration(500)
                    .setStartDelay(100L * (i + 1))
                    .start()
            }
        }
    }

    private fun setupNavigation() {
        findViewById<View>(R.id.btnNotification).setOnClickListener {
            Toast.makeText(this, R.string.notifications_empty, Toast.LENGTH_SHORT).show()
        }
        findViewById<View>(R.id.btnReport).setOnClickListener {
            startActivity(Intent(this, ReportActivity::class.java))
        }
        findViewById<View>(R.id.btnChat).setOnClickListener {
            startActivity(Intent(this, ChatActivity::class.java))
        }
        findViewById<View>(R.id.btnHotelServices).setOnClickListener {
            startActivity(Intent(this, HotelServicesActivity::class.java))
        }
        findViewById<View>(R.id.tvRemoteControl).setOnClickListener {
            startActivity(Intent(this, TvRemoteActivity::class.java))
        }
        findViewById<View>(R.id.cardRoomAccess).setOnClickListener {
            startActivity(
                Intent(this, RoomAccessActivity::class.java).apply {
                    putExtra(RoomAccessActivity.EXTRA_ROOM_TYPE, "DLX")
                    putExtra(RoomAccessActivity.EXTRA_BED_TYPE, "DBL")
                    putExtra(RoomAccessActivity.EXTRA_ROOM, roomNumber)
                    putExtra(RoomAccessActivity.EXTRA_FLOOR, roomNumber.firstOrNull()?.toString() ?: "4")
                }
            )
        }
    }

    private fun setupHeader() {
        findViewById<TextView>(R.id.tvRoomNumber).text =
            getString(R.string.room_label, roomNumber)
        findViewById<TextView>(R.id.tvCountdown).text = "23 : 11 : 06"
    }

    private fun setupAcControls() {
        val tempCard = findViewById<View>(R.id.cardTemperature)
        val speedCard = findViewById<View>(R.id.cardSpeed)

        tempCard.findViewById<TextView>(R.id.tvControlLabel).text =
            getString(R.string.temperature)
        speedCard.findViewById<TextView>(R.id.tvControlLabel).text =
            getString(R.string.speed)

        updateTemperatureDisplay(tempCard)
        updateSpeedDisplay(speedCard)

        tempCard.findViewById<ImageButton>(R.id.btnDecrease).setOnClickListener {
            if (temperature > 16) {
                temperature--
                updateTemperatureDisplay(tempCard)
            }
        }
        tempCard.findViewById<ImageButton>(R.id.btnIncrease).setOnClickListener {
            if (temperature < 30) {
                temperature++
                updateTemperatureDisplay(tempCard)
            }
        }
        speedCard.findViewById<ImageButton>(R.id.btnDecrease).setOnClickListener {
            if (fanSpeed > 1) {
                fanSpeed--
                updateSpeedDisplay(speedCard)
            }
        }
        speedCard.findViewById<ImageButton>(R.id.btnIncrease).setOnClickListener {
            if (fanSpeed < 5) {
                fanSpeed++
                updateSpeedDisplay(speedCard)
            }
        }

        findViewById<MaterialSwitch>(R.id.switchAc).setOnCheckedChangeListener { _, isChecked ->
            tempCard.alpha = if (isChecked) 1f else 0.4f
            speedCard.alpha = if (isChecked) 1f else 0.4f
            tempCard.isEnabled = isChecked
            speedCard.isEnabled = isChecked
        }
    }

    private fun updateTemperatureDisplay(card: View) {
        card.findViewById<TextView>(R.id.tvControlValue).text =
            getString(R.string.temperature_value, temperature)
    }

    private fun updateSpeedDisplay(card: View) {
        card.findViewById<TextView>(R.id.tvControlValue).text = fanSpeed.toString()
    }

    private fun setupLightControls() {
        val lightIds = listOf(R.id.light1, R.id.light2, R.id.light3, R.id.light4)
        lightIds.forEachIndexed { index, id ->
            val card = findViewById<View>(id)
            card.findViewById<TextView>(R.id.tvLightLabel).text =
                getString(R.string.light_number, index + 1)
            updateLightCard(card, lightStates[index])
            card.setOnClickListener {
                lightStates[index] = !lightStates[index]
                updateLightCard(card, lightStates[index])
                syncAllLightsSwitch()
            }
        }
    }

    private fun setupMasterSwitches() {
        val switchAllLights = findViewById<MaterialSwitch>(R.id.switchAllLights)
        switchAllLights.setOnCheckedChangeListener { _, isChecked ->
            lightStates.fill(isChecked)
            listOf(R.id.light1, R.id.light2, R.id.light3, R.id.light4).forEachIndexed { index, id ->
                updateLightCard(findViewById(id), lightStates[index])
            }
        }
        switchAllLights.isChecked = lightStates.all { it }
    }

    private fun syncAllLightsSwitch() {
        findViewById<MaterialSwitch>(R.id.switchAllLights).isChecked =
            lightStates.all { it }
    }

    private fun updateLightCard(card: View, isOn: Boolean) {
        val icon = card.findViewById<ImageView>(R.id.ivLightIcon)
        card.setBackgroundResource(
            if (isOn) R.drawable.bg_light_active else R.drawable.bg_light_inactive
        )
        icon.setImageResource(
            if (isOn) R.drawable.ic_lightbulb_on else R.drawable.ic_lightbulb_off
        )
    }

    companion object {
        const val EXTRA_ROOM = "room"
    }
}
