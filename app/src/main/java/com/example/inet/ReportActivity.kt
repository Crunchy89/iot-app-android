package com.example.inet

import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.inet.util.WindowInsetsHelper
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.MaterialAutoCompleteTextView
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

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
        val otherCategory = getString(R.string.report_category_other)

        val categoryDropdown = findViewById<MaterialAutoCompleteTextView>(R.id.etCategory)
        val tilOtherCategory = findViewById<TextInputLayout>(R.id.tilOtherCategory)
        val etOtherCategory = findViewById<TextInputEditText>(R.id.etOtherCategory)
        val etDetails = findViewById<TextInputEditText>(R.id.etDetails)

        categoryDropdown.setSimpleItems(categories)
        categoryDropdown.setOnItemClickListener { _, _, _, _ ->
            val selected = categoryDropdown.text?.toString()?.trim().orEmpty()
            val showOther = selected == otherCategory
            tilOtherCategory.visibility = if (showOther) View.VISIBLE else View.GONE
            if (!showOther) {
                etOtherCategory.text?.clear()
            }
        }

        findViewById<ImageButton>(R.id.btnBack).setOnClickListener { finish() }
        findViewById<MaterialButton>(R.id.btnSubmitReport).setOnClickListener {
            val category = categoryDropdown.text?.toString()?.trim()
            if (category.isNullOrEmpty()) {
                Toast.makeText(this, R.string.report_select_category, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (category == otherCategory) {
                val otherText = etOtherCategory.text?.toString()?.trim()
                if (otherText.isNullOrEmpty()) {
                    Toast.makeText(this, R.string.report_empty_other_category, Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }
            }

            val details = etDetails.text?.toString()?.trim()
            if (details.isNullOrEmpty()) {
                Toast.makeText(this, R.string.report_empty_details, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            Toast.makeText(this, R.string.report_submitted, Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
