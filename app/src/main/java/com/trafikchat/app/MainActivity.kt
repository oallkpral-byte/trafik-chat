package com.trafikchat.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {

    private val bg = Color.rgb(13, 17, 18)
    private val panel = Color.rgb(24, 31, 31)
    private val green = Color.rgb(0, 210, 135)
    private val white = Color.WHITE
    private val muted = Color.rgb(150, 165, 160)

    private fun dp(value: Int): Int =
        (value * resources.displayMetrics.density).toInt()

    private fun text(
        value: String,
        size: Float,
        color: Int,
        bold: Boolean = false
    ): TextView {
        return TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            if (bold) setTypeface(null, Typeface.BOLD)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = bg
        window.navigationBarColor = bg

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(bg)
            setPadding(dp(20), dp(18), dp(20), dp(12))
        }

        val header = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }

        val logo = TextView(this).apply {
            text = "T"
            textSize = 25f
            gravity = Gravity.CENTER
            setTextColor(bg)
            setTypeface(null, Typeface.BOLD)
            setBackgroundColor(green)
            layoutParams = LinearLayout.LayoutParams(dp(46), dp(46))
        }

        val titleBox = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(12), 0, 0, 0)
        }

        titleBox.addView(text("TRAFIK CHAT", 21f, white, true))
        titleBox.addView(text("YOUR MESSENGER", 10f, green, true))

        header.addView(logo)
        header.addView(titleBox)

        val spacer = View(this)
        header.addView(spacer, LinearLayout.LayoutParams(0, 1, 1f))

        val profile = text("●", 22f, green)
        header.addView(profile)

        root.addView(header)

        val heading = text("Сообщения", 27f, white, true)
        heading.setPadding(0, dp(35), 0, dp(18))
        root.addView(heading)

        val search = EditText(this).apply {
            hint = "Поиск контактов и чатов"
            textSize = 14f
            setTextColor(white)
            setHintTextColor(muted)
            setSingleLine(true)
            setPadding(dp(16), 0, dp(16), 0)
            background = android.graphics.drawable.GradientDrawable().apply {
                setColor(panel)
                cornerRadius = dp(14).toFloat()
            }
        }

        root.addView(search, LinearLayout.LayoutParams(
            -1, dp(52)
        ))

        val row = LinearLayout(this).apply {
            gravity = Gravity.CENTER_VERTICAL
            setPadding(0, dp(28), 0, dp(15))
        }

        row.addView(text("Все чаты", 16f, white, true))
        val rowSpace = View(this)
        row.addView(rowSpace, LinearLayout.LayoutParams(0, 1, 1f))
        row.addView(text("0 чатов", 12f, muted))

        root.addView(row)

        val empty = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(dp(15), dp(35), dp(15), dp(35))
        }

        empty.addView(text("✉", 48f, green))
        val emptyTitle = text("Пока нет сообщений", 19f, white, true)
        emptyTitle.setPadding(0, dp(15), 0, dp(8))
        empty.addView(emptyTitle)

        empty.addView(text(
            "Начните общение, добавив новый контакт.",
            13f, muted
        ))

        root.addView(empty, LinearLayout.LayoutParams(
            -1, 0, 1f
        ))

        val button = Button(this).apply {
            text = "＋  НОВЫЙ ЧАТ"
            textSize = 14f
            setTextColor(bg)
            setTypeface(null, Typeface.BOLD)
            background = android.graphics.drawable.GradientDrawable().apply {
                setColor(green)
                cornerRadius = dp(14).toFloat()
            }
            setOnClickListener {
                Toast.makeText(
                    this@MainActivity,
                    "Создание чатов добавим следующим этапом",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        root.addView(button, LinearLayout.LayoutParams(
            -1, dp(54)
        ))

        val footer = text(
            "TRAFIK CHAT  •  VERSION 1.0.0",
            10f, muted
        )
        footer.gravity = Gravity.CENTER
        footer.setPadding(0, dp(18), 0, dp(8))
        root.addView(footer)

        setContentView(root)
    }
}
