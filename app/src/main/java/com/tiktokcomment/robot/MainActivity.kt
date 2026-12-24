
package com.tiktokcomment.robot

import android.app.Activity
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.content.Context
import android.content.ClipboardManager
import android.content.ClipData
import android.widget.*

class MainActivity : Activity() {

    private val handler = Handler(Looper.getMainLooper())
    private val inputs = mutableListOf<EditText>()
    private var running = false
    private var interval = 5
    private var comments = listOf<String>()
    private var index = 0
    private var randomMode = true
    private var selectedFolder = 1

    private lateinit var seconds: EditText
    private lateinit var random: CheckBox
    private lateinit var status: TextView
    private lateinit var root: LinearLayout

    private fun prefs() =
        getSharedPreferences(
            if (selectedFolder == 1) "comments" else "comments_$selectedFolder",
            Context.MODE_PRIVATE
        )

    private val task = object : Runnable {
        override fun run() {
            if (!running || comments.isEmpty()) return

            val comment = comments[index]
            val clipboard = getSystemService(CLIPBOARD_SERVICE) as ClipboardManager
            clipboard.setPrimaryClip(ClipData.newPlainText("Comment", comment))

            status.text = "Copied: $comment"

            Toast.makeText(
                this@MainActivity,
                "کۆمێنت ئامادەیە",
                Toast.LENGTH_SHORT
            ).show()

            index++

            if (index >= comments.size) {
                index = 0
                if (randomMode) comments = comments.shuffled()
            }

            handler.postDelayed(this, interval * 1000L)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showFolders()
    }

    private fun prepareRoot() {
        root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 24, 24, 24)
        }
    }

    private fun showFolders() {
        running = false
        handler.removeCallbacks(task)
        prepareRoot()

        root.addView(TextView(this).apply {
            text = "TikTok Comment Robot"
            textSize = 25f
            setPadding(0, 20, 0, 30)
        })

        repeat(3) { i ->
            root.addView(Button(this).apply {
                text = "فۆڵدەری ${i + 1}"
                textSize = 20f
                setOnClickListener {
                    selectedFolder = i + 1
                    showComments()
                }
            })
        }

        setContentView(ScrollView(this).apply {
            addView(root)
        })
    }

    private fun showComments() {
        inputs.clear()
        prepareRoot()

        root.addView(Button(this).apply {
            text = "← گەڕانەوە بۆ فۆڵدەرەکان"
            setOnClickListener {
                saveData()
                showFolders()
            }
        })

        root.addView(TextView(this).apply {
            text = "فۆڵدەری $selectedFolder"
            textSize = 24f
            setPadding(0, 20, 0, 20)
        })

        repeat(10) { i ->
            val input = EditText(this).apply {
                hint = "Comment ${i + 1}"
                setText(prefs().getString("comment$i", ""))
                textSize = 17f
            }
            inputs.add(input)
            root.addView(input)
        }

        seconds = EditText(this).apply {
            hint = "Seconds between comments"
            inputType = 2
            setText(prefs().getString("seconds", "5"))
        }
        root.addView(seconds)

        random = CheckBox(this).apply {
            text = "Random order"
            isChecked = prefs().getBoolean("random", true)
        }
        root.addView(random)

        status = TextView(this).apply {
            text = "Ready"
            textSize = 16f
            setPadding(0, 15, 0, 15)
        }
        root.addView(status)

        root.addView(Button(this).apply {
            text = "START"
            setOnClickListener {
                saveData()

                comments = inputs.map {
                    it.text.toString().trim()
                }.filter {
                    it.isNotEmpty()
                }

                if (comments.isEmpty()) {
                    status.text = "Enter at least one comment"
                    return@setOnClickListener
                }

                interval = seconds.text.toString()
                    .toIntOrNull()?.coerceAtLeast(1) ?: 5

                randomMode = random.isChecked

                if (randomMode) comments = comments.shuffled()

                index = 0
                running = true
                handler.removeCallbacks(task)
                status.text = "Running..."
                task.run()
            }
        })

        root.addView(Button(this).apply {
            text = "STOP"
            setOnClickListener {
                running = false
                handler.removeCallbacks(task)
                status.text = "Stopped"
            }
        })

        setContentView(ScrollView(this).apply {
            addView(root)
        })
    }

    private fun saveData() {
        if (!::seconds.isInitialized || !::random.isInitialized) return

        prefs().edit().apply {
            inputs.forEachIndexed { i, input ->
                putString("comment$i", input.text.toString())
            }
            putString("seconds", seconds.text.toString())
            putBoolean("random", random.isChecked)
            apply()
        }
    }

    override fun onPause() {
        if (inputs.isNotEmpty()) saveData()
        super.onPause()
    }

    override fun onDestroy() {
        running = false
        handler.removeCallbacks(task)
        super.onDestroy()
    }
}
