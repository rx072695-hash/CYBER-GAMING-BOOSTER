
package com.example.cybergamingbooster

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.provider.Settings
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Button

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(24, 24, 24, 24)
            setBackgroundColor(Color.rgb(10, 15, 30))
        }

        fun addText(text: String, size: Float) {
            val view = TextView(this).apply {
                this.text = text
                textSize = size
                setTextColor(Color.WHITE)
                gravity = Gravity.CENTER
                setPadding(8, 16, 8, 16)
            }
            layout.addView(view)
        }

        fun addButton(text: String, action: () -> Unit) {
            val button = Button(this).apply {
                this.text = text
                setOnClickListener { action() }
            }
            layout.addView(
                button,
                LinearLayout.LayoutParams(
                    -1, -2
                )
            )
        }

        addText("CYBER GAMING BOOSTER", 25f)
        addText("YOUR GAMING COMMAND CENTER", 14f)
        addText("Welcome Gamer!", 20f)

        addButton("DEVICE SETTINGS") {
            startActivity(Intent(Settings.ACTION_SETTINGS))
        }

        addButton("DISPLAY SETTINGS") {
            startActivity(Intent(Settings.ACTION_DISPLAY_SETTINGS))
        }

        addButton("SOUND SETTINGS") {
            startActivity(Intent(Settings.ACTION_SOUND_SETTINGS))
        }

        addButton("ABOUT APP") {
            addText("CYBER GAMING BOOSTER v1.0", 16f)
        }

        setContentView(layout)
    }
}
