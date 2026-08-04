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
            val statusBars = insets.getInsets(WindowInsetsCompat.Type.statusBars())
            v.updatePadding(bottom = 0)
            contentRoot.updatePadding(
                top = statusBars.top + headerInset,
                left = statusBars.left + screenPadding,
                right = statusBars.right + screenPadding,
            )
            insets
        }
        ViewCompat.requestApplyInsets(scrollView)
    }

    fun applyScreenInsets(root: View, contentRoot: View) {
        val headerInset = root.resources.getDimensionPixelSize(R.dimen.iot_header_top_inset)
        val screenPadding = root.resources.getDimensionPixelSize(R.dimen.iot_screen_padding)

        ViewCompat.setOnApplyWindowInsetsListener(root) { v, insets ->
            val statusBars = insets.getInsets(WindowInsetsCompat.Type.statusBars())
            v.updatePadding(bottom = 0)
            contentRoot.updatePadding(
                top = statusBars.top + headerInset,
                left = statusBars.left + screenPadding,
                right = statusBars.right + screenPadding,
            )
            insets
        }
        ViewCompat.requestApplyInsets(root)
    }

    fun applyChatInsets(root: View, toolbar: View, inputBar: View) {
        ViewCompat.setOnApplyWindowInsetsListener(root) { _, insets ->
            val statusBars = insets.getInsets(WindowInsetsCompat.Type.statusBars())
            toolbar.updatePadding(top = statusBars.top)
            inputBar.updatePadding(bottom = 0)
            insets
        }
        ViewCompat.requestApplyInsets(root)
    }
}
