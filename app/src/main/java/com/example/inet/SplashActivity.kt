package com.example.inet

import android.animation.ObjectAnimator
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.view.animation.AccelerateDecelerateInterpolator
import android.view.animation.OvershootInterpolator
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.inet.util.SessionManager

class SplashActivity : AppCompatActivity() {

    private val handler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_splash)

        animateSplash()
        handler.postDelayed({ navigateNext() }, SPLASH_DURATION_MS)
    }

    private fun animateSplash() {
        val logo = findViewById<View>(R.id.ivLogo)
        val brand = findViewById<View>(R.id.tvBrandName)
        val tagline = findViewById<View>(R.id.tvTagline)

        logo.scaleX = 0.5f
        logo.scaleY = 0.5f
        logo.alpha = 0f
        brand.alpha = 0f
        brand.translationY = 30f
        tagline.alpha = 0f

        logo.animate()
            .alpha(1f)
            .scaleX(1f)
            .scaleY(1f)
            .setDuration(800)
            .setInterpolator(OvershootInterpolator())
            .start()

        brand.animate()
            .alpha(1f)
            .translationY(0f)
            .setStartDelay(300)
            .setDuration(600)
            .setInterpolator(AccelerateDecelerateInterpolator())
            .start()

        tagline.animate()
            .alpha(1f)
            .setStartDelay(500)
            .setDuration(600)
            .start()

        ObjectAnimator.ofFloat(findViewById(R.id.dotActive), View.ALPHA, 0.4f, 1f).apply {
            duration = 800
            repeatCount = ObjectAnimator.INFINITE
            repeatMode = ObjectAnimator.REVERSE
            start()
        }
    }

    private fun navigateNext() {
        val session = SessionManager(this)
        val intent = if (session.isLoggedIn) {
            Intent(this, MainActivity::class.java)
        } else {
            Intent(this, LoginActivity::class.java)
        }
        startActivity(intent)
        finish()
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
    }

    override fun onDestroy() {
        handler.removeCallbacksAndMessages(null)
        super.onDestroy()
    }

    companion object {
        private const val SPLASH_DURATION_MS = 2800L
    }
}
