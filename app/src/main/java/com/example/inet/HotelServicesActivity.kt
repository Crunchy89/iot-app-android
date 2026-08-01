package com.example.inet

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.inet.model.HotelServices
import com.example.inet.util.WindowInsetsHelper
import com.google.android.material.button.MaterialButton

class HotelServicesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_hotel_services)

        WindowInsetsHelper.applyScrollInsets(
            findViewById(R.id.root),
            findViewById(R.id.contentRoot),
        )

        findViewById<ImageButton>(R.id.btnBack).setOnClickListener { finish() }
        findViewById<View>(R.id.cardChat).setOnClickListener {
            startActivity(Intent(this, ChatActivity::class.java))
        }
        findViewById<View>(R.id.cardReport).setOnClickListener {
            startActivity(Intent(this, ReportActivity::class.java))
        }

        setupServiceList()
    }

    private fun setupServiceList() {
        val container = findViewById<LinearLayout>(R.id.layoutServicesList)
        val inflater = LayoutInflater.from(this)

        HotelServices.items.forEachIndexed { index, service ->
            if (index > 0) {
                container.addView(
                    View(this).apply {
                        layoutParams = LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            resources.getDimensionPixelSize(R.dimen.divider_height),
                        )
                        setBackgroundResource(R.drawable.divider_horizontal)
                    }
                )
            }

            val row = inflater.inflate(R.layout.item_hotel_service_detail, container, false)
            row.findViewById<ImageView>(R.id.ivServiceIcon).setImageResource(service.iconRes)
            row.findViewById<TextView>(R.id.tvServiceName).setText(service.nameRes)
            row.findViewById<TextView>(R.id.tvServiceDesc).setText(service.descRes)
            row.findViewById<TextView>(R.id.tvServicePrice).setText(service.priceRes)
            row.findViewById<MaterialButton>(R.id.btnOrder).setOnClickListener {
                Toast.makeText(
                    this,
                    getString(R.string.service_order_placed, getString(service.nameRes)),
                    Toast.LENGTH_SHORT,
                ).show()
            }
            container.addView(row)
        }
    }
}
