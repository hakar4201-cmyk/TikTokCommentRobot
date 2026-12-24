package com.tiktokcomment.robot

import android.app.Activity
import android.os.Bundle
import android.widget.*

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(20, 20, 20, 20)
        }

        val title = TextView(this).apply {
            text = "TikTok Comment Robot"
            textSize = 24f
        }
        layout.addView(title)

        repeat(10) {
            layout.addView(EditText(this).apply {
                hint = "Comment ${it + 1}"
            })
        }

        val seconds = EditText(this).apply {
            hint = "Seconds between comments"
            inputType = 2
        }
        layout.addView(seconds)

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
