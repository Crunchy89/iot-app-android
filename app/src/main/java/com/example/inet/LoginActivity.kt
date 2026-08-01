package com.example.inet

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.inet.util.SessionManager
import com.example.inet.util.WindowInsetsHelper
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)

        WindowInsetsHelper.applyScrollInsets(
            findViewById(R.id.root),
            findViewById(R.id.contentRoot),
        )

        val tilRoom = findViewById<TextInputLayout>(R.id.tilRoomNumber)
        val tilBooking = findViewById<TextInputLayout>(R.id.tilBookingCode)
        val etRoom = findViewById<TextInputEditText>(R.id.etRoomNumber)
        val etBooking = findViewById<TextInputEditText>(R.id.etBookingCode)

        findViewById<TextView>(R.id.tvDemoHint).text = getString(
            R.string.demo_credentials,
            getString(R.string.demo_room_number),
            getString(R.string.demo_booking_code),
        )

        fillDemoCredentials(etRoom, etBooking)

        findViewById<MaterialButton>(R.id.btnUseDemo).setOnClickListener {
            fillDemoCredentials(etRoom, etBooking)
            tilRoom.error = null
            tilBooking.error = null
        }

        findViewById<MaterialButton>(R.id.btnLogin).setOnClickListener {
            tilRoom.error = null
            tilBooking.error = null

            val room = etRoom.text?.toString()?.trim().orEmpty()
            val code = etBooking.text?.toString()?.trim().orEmpty()

            var valid = true
            if (room.isEmpty()) {
                tilRoom.error = getString(R.string.error_room_required)
                valid = false
            }
            if (code.isEmpty()) {
                tilBooking.error = getString(R.string.error_booking_required)
                valid = false
            }
            if (!valid) return@setOnClickListener

            SessionManager(this).login(room)
            Toast.makeText(this, R.string.login_success, Toast.LENGTH_SHORT).show()
            startActivity(
                Intent(this, MainActivity::class.java).apply {
                    putExtra(MainActivity.EXTRA_ROOM, room)
                }
            )
            finish()
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        }

        findViewById<View>(R.id.cardLogin).apply {
            alpha = 0f
            translationY = 60f
            animate()
                .alpha(1f)
                .translationY(0f)
                .setDuration(700)
                .setStartDelay(200)
                .start()
        }
    }

    private fun fillDemoCredentials(
        etRoom: TextInputEditText,
        etBooking: TextInputEditText,
    ) {
        etRoom.setText(getString(R.string.demo_room_number))
        etBooking.setText(getString(R.string.demo_booking_code))
    }
}
