package com.trafikchat.app

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.net.Uri
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 35, 24, 24)
            setBackgroundColor(Color.rgb(15, 20, 29))
        }

        fun addText(text: String, size: Float, color: Int) {
            layout.addView(TextView(this).apply {
                this.text = text
                textSize = size
                setTextColor(color)
                gravity = Gravity.CENTER
                setPadding(0, 15, 0, 15)
            })
        }

        fun addInput(hintText: String, multiline: Boolean = false): EditText {
            val field = EditText(this).apply {
                hint = hintText
                setHintTextColor(Color.GRAY)
                setTextColor(Color.WHITE)
                textSize = 16f
                setPadding(16, 12, 16, 12)
                setBackgroundColor(Color.rgb(35, 43, 56))
                if (multiline) {
                    minLines = 4
                    gravity = Gravity.TOP
                }
            }

            layout.addView(field, LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                if (multiline) 150 else 60
            ).apply {
                bottomMargin = 18
            })

            return field
        }

        addText("TRAFIK CHAT", 28f, Color.WHITE)
        addText("Сообщения через WhatsApp", 16f, Color.LTGRAY)

        val phoneInput = addInput("Номер получателя, например 491234567890")
        val messageInput = addInput("Напиши сообщение...", true)

        val sendButton = Button(this).apply {
            text = "ОТПРАВИТЬ В WHATSAPP"
            textSize = 15f
            setOnClickListener {
                val phone = phoneInput.text.toString()
                    .filter { it.isDigit() }
                val message = messageInput.text.toString().trim()

                if (phone.length < 7) {
                    Toast.makeText(
                        this@MainActivity,
                        "Проверь номер телефона",
                        Toast.LENGTH_SHORT
                    ).show()
                    return@setOnClickListener
                }

                if (message.isEmpty()) {
                    Toast.makeText(
                        this@MainActivity,
                        "Напиши сообщение",
                        Toast.LENGTH_SHORT
                    ).show()
                    return@setOnClickListener
                }

                val url = "https://wa.me/$phone?text=${Uri.encode(message)}"
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))

                try {
                    startActivity(intent)
                } catch (e: Exception) {
                    Toast.makeText(
                        this@MainActivity,
                        "Не удалось открыть WhatsApp",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }

        layout.addView(sendButton)

        addText(
            "Сообщения отправляются через официальный WhatsApp. Перед отправкой проверь текст в WhatsApp.",
            13f,
            Color.LTGRAY
        )

        setContentView(layout)
    }
}
