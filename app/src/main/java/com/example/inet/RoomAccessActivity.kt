package com.example.inet

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.inet.util.QrCodeGenerator
import com.example.inet.util.WindowInsetsHelper
import com.google.android.material.button.MaterialButton
import java.util.UUID

class RoomAccessActivity : AppCompatActivity() {

    private lateinit var ivQrCode: ImageView
    private var currentToken = ""
    private val handler = Handler(Looper.getMainLooper())
    private val refreshRunnable = Runnable { generateQrCode() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_room_access)

        val root = findViewById<android.view.View>(R.id.root)
        val contentRoot = findViewById<android.view.View>(R.id.contentRoot)
        WindowInsetsHelper.applyScreenInsets(root, contentRoot)

        ivQrCode = findViewById(R.id.ivQrCode)

        findViewById<TextView>(R.id.tvRoomType).text = intent.getStringExtra(EXTRA_ROOM_TYPE) ?: "DLX"
        findViewById<TextView>(R.id.tvBedType).text = intent.getStringExtra(EXTRA_BED_TYPE) ?: "DBL"
        findViewById<TextView>(R.id.tvRoom).text = intent.getStringExtra(EXTRA_ROOM) ?: "408"
        findViewById<TextView>(R.id.tvFloor).text = intent.getStringExtra(EXTRA_FLOOR) ?: "4"

        findViewById<ImageButton>(R.id.btnBack).setOnClickListener { finish() }
        findViewById<MaterialButton>(R.id.btnShare).setOnClickListener { shareRoomKey() }
        findViewById<MaterialButton>(R.id.btnInRoomControl).setOnClickListener { finish() }

        generateQrCode()
    }

    private fun generateQrCode() {
        val room = findViewById<TextView>(R.id.tvRoom).text
        currentToken = UUID.randomUUID().toString()
        val payload = "DEMO-ROOM-$room-$currentToken"
        val size = resources.getDimensionPixelSize(R.dimen.qr_code_size)
        ivQrCode.setImageBitmap(QrCodeGenerator.generate(payload, size))
        scheduleRefresh()
    }

    private fun scheduleRefresh() {
        handler.removeCallbacks(refreshRunnable)
        handler.postDelayed(refreshRunnable, REFRESH_INTERVAL_MS)
    }

    private fun shareRoomKey() {
        val room = findViewById<TextView>(R.id.tvRoom).text
        val shareText = getString(R.string.share_room_key_message, room, currentToken)
        startActivity(
            Intent.createChooser(
                Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, shareText)
                },
                getString(R.string.share),
            )
        )
    }

    override fun onDestroy() {
        handler.removeCallbacks(refreshRunnable)
        super.onDestroy()
    }

    companion object {
        const val EXTRA_ROOM_TYPE = "room_type"
        const val EXTRA_BED_TYPE = "bed_type"
        const val EXTRA_ROOM = "room"
        const val EXTRA_FLOOR = "floor"
        private const val REFRESH_INTERVAL_MS = 10 * 60 * 1000L
    }
}
