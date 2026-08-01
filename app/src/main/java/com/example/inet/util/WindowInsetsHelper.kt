package com.example.inet.util

import android.view.View
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import com.example.inet.R

object WindowInsetsHelper {

    fun applyScrollInsets(scrollView: View, contentRoot: View) {
        val headerInset = scrollView.resources.getDimensionPixelSize(R.dimen.iot_header_top_inset)
        val screenPadding = scrollView.resources.getDimensionPixelSize(R.dimen.iot_screen_padding)

        ViewCompat.setOnApplyWindowInsetsListener(scrollView) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.updatePadding(bottom = systemBars.bottom)
            contentRoot.updatePadding(
                top = systemBars.top + headerInset,
                left = systemBars.left + screenPadding,
                right = systemBars.right + screenPadding,
            )
            insets
        }
        ViewCompat.requestApplyInsets(scrollView)
    }

    fun applyScreenInsets(root: View, contentRoot: View) {
        val headerInset = root.resources.getDimensionPixelSize(R.dimen.iot_header_top_inset)
        val screenPadding = root.resources.getDimensionPixelSize(R.dimen.iot_screen_padding)

        ViewCompat.setOnApplyWindowInsetsListener(root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.updatePadding(bottom = systemBars.bottom)
            contentRoot.updatePadding(
                top = systemBars.top + headerInset,
                left = systemBars.left + screenPadding,
                right = systemBars.right + screenPadding,
            )
            insets
        }
        ViewCompat.requestApplyInsets(root)
    }

    fun applyChatInsets(root: View, toolbar: View, inputBar: View) {
        ViewCompat.setOnApplyWindowInsetsListener(root) { _, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            toolbar.updatePadding(top = systemBars.top)
            inputBar.updatePadding(bottom = systemBars.bottom)
            insets
        }
        ViewCompat.requestApplyInsets(root)
    }
}
