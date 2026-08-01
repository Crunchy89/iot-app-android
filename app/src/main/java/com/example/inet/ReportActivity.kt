package com.example.inet

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ImageButton
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.inet.util.WindowInsetsHelper
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.MaterialAutoCompleteTextView
import com.google.android.material.textfield.TextInputEditText

class ReportActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_report)

        WindowInsetsHelper.applyScrollInsets(
            findViewById(R.id.root),
            findViewById(R.id.contentRoot),
        )

        val categories = resources.getStringArray(R.array.report_categories)
        findViewById<MaterialAutoCompleteTextView>(R.id.etCategory).apply {
            setAdapter(ArrayAdapter(this@ReportActivity, android.R.layout.simple_dropdown_item_1line, categories))
            setText(categories[0], false)
        }

        findViewById<ImageButton>(R.id.btnBack).setOnClickListener { finish() }
        findViewById<MaterialButton>(R.id.btnSubmitReport).setOnClickListener {
            val details = findViewById<TextInputEditText>(R.id.etDetails).text?.toString()?.trim()
            if (details.isNullOrEmpty()) {
                Toast.makeText(this, R.string.report_empty_details, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            Toast.makeText(this, R.string.report_submitted, Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
