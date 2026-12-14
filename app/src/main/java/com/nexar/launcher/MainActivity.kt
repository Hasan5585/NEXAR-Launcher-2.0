package com.nexar.launcher

import android.app.Activity
import android.app.AlertDialog
import android.os.Bundle
import android.view.Gravity
import android.view.KeyEvent
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.content.res.Configuration
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : Activity() {
    private val bg = Color.rgb(16, 22, 34)
    private val card = Color.rgb(27, 45, 69)
    private val accent = Color.rgb(54, 184, 255)
    private lateinit var root: LinearLayout
    private var isPersian = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        isPersian = resources.configuration.locales[0]?.language != "en"
        renderHome()
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()

    private fun rounded(color: Int, radius: Int = 18): GradientDrawable =
        GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(radius).toFloat()
        }

    private fun label(text: String, size: Float, color: Int, bold: Boolean = false): TextView =
        TextView(this).apply {
            this.text = text
            textSize = size
            setTextColor(color)
            if (bold) setTypeface(typeface, Typeface.BOLD)
            gravity = Gravity.CENTER_VERTICAL
        }

    private fun renderHome() {
        root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(42), dp(28), dp(42), dp(24))
            setBackgroundColor(bg)
            layoutDirection = if (isPersian) View.LAYOUT_DIRECTION_RTL else View.LAYOUT_DIRECTION_LTR
        }

        val header = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }
        val brand = label("NEXAR", 30f, Color.WHITE, true)
        brand.letterSpacing = 0.12f
        header.addView(brand, LinearLayout.LayoutParams(0, dp(54), 1f))
        val date = SimpleDateFormat("EEE, dd MMM", Locale.getDefault()).format(Date())
        header.addView(label(date, 15f, Color.LTGRAY))
        root.addView(header)

        val hero = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(28), dp(22), dp(28), dp(22))
            background = rounded(Color.rgb(23, 54, 83), 22)
        }
        val welcome = if (isPersian) "تجربه هوشمند تلویزیون" else "A smarter TV experience"
        hero.addView(label(welcome, 27f, Color.WHITE, true))
        hero.addView(label("CINEMATIC • CONNECTED • PERSONAL", 12f, accent))
        val heroParams = LinearLayout.LayoutParams(-1, dp(150))
        heroParams.topMargin = dp(24)
        root.addView(hero, heroParams)

        val section = if (isPersian) "برنامه‌ها و امکانات" else "Apps & Features"
        val sectionView = label(section, 19f, Color.WHITE, true)
        val sectionParams = LinearLayout.LayoutParams(-1, dp(54))
        sectionParams.topMargin = dp(12)
        root.addView(sectionView, sectionParams)

        val grid = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        val items = if (isPersian)
            listOf("برنامه‌ها", "اتصال گوشی", "پس‌زمینه", "تنظیمات")
        else
            listOf("Apps", "Connect", "Wallpapers", "Settings")

        items.forEachIndexed { index, title ->
            val button = Button(this).apply {
                text = title
                textSize = 16f
                isAllCaps = false
                setTextColor(Color.WHITE)
                background = rounded(if (index == 0) Color.rgb(23, 74, 112) else card, 16)
                stateListAnimator = null
                setPadding(dp(8), dp(8), dp(8), dp(8))
                setOnClickListener { showFeature(title) }
                nextFocusRightId = View.NO_ID
            }
            val params = LinearLayout.LayoutParams(0, dp(104), 1f)
            if (index > 0) params.marginStart = dp(12)
            grid.addView(button, params)
        }
        val gridParams = LinearLayout.LayoutParams(-1, dp(104))
        root.addView(grid, gridParams)

        val footer = label(
            if (isPersian) "نسخه هسته اولیه • NEXAR 2.0" else "Core foundation • NEXAR 2.0",
            12f, Color.GRAY
        )
        val footerParams = LinearLayout.LayoutParams(-1, dp(48))
        footerParams.topMargin = dp(10)
        root.addView(footer, footerParams)

        setContentView(root)
        if (grid.childCount > 0) grid.getChildAt(0).requestFocus()
    }

    private fun showFeature(title: String) {
        val message = if (isPersian)
            "این بخش در مراحل بعدی توسعه NEXAR پیاده‌سازی می‌شود."
        else
            "This feature will be implemented in the next NEXAR development stages."
        AlertDialog.Builder(this)
            .setTitle(title)
            .setMessage(message)
            .setPositiveButton(if (isPersian) "متوجه شدم" else "OK", null)
            .show()
    }

    override fun onBackPressed() {
        AlertDialog.Builder(this)
            .setTitle(if (isPersian) "خروج از NEXAR؟" else "Exit NEXAR?")
            .setMessage(if (isPersian) "آیا می‌خواهید از لانچر خارج شوید؟" else "Do you want to exit the launcher?")
            .setNegativeButton(if (isPersian) "ماندن" else "Stay") { dialog, _ -> dialog.dismiss() }
            .setPositiveButton(if (isPersian) "خروج" else "Exit") { _, _ -> finish() }
            .show()
    }
}
