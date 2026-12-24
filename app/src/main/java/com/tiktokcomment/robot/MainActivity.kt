package com.tiktokcomment.robot

import android.app.Activity
import android.os.Bundle
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 24, 24, 24)
        }

        val title = TextView(this).apply {
            text = "TikTok Comment Robot"
            textSize = 24f
        }

        layout.addView(title)

        val comments = mutableListOf<EditText>()

        repeat(10) {
            val input = EditText(this).apply {
                hint = "Comment ${it + 1}"
            }
            comments.add(input)
            layout.addView(input)
        }

        val seconds = EditText(this).apply {
            hint = "Interval (seconds)"
            inputType = 2
        }

        layout.addView(seconds)

        val random = CheckBox(this).apply {
            text = "Random order"
            isChecked = true
        }

        layout.addView(random)

        val start = Button(this).apply {
            text = "START"
        }

        layout.addView(start)

        val stop = Button(this).apply {
            text = "STOP"
        }

        layout.addView(stop)

        setContentView(layout)
    }
}
