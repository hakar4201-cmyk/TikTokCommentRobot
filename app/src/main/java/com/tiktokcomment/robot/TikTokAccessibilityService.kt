
package com.tiktokcomment.robot

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityNodeInfo
import android.content.ClipboardManager
import android.content.Context
import android.os.Handler
import android.os.Looper
import android.os.Bundle

class TikTokAccessibilityService : AccessibilityService() {

    private val handler = Handler(Looper.getMainLooper())
    private var lastInserted = ""

    private val checker = object : Runnable {
        override fun run() {
            insertComment()
            handler.postDelayed(this, 500)
        }
    }

    override fun onServiceConnected() {
        super.onServiceConnected()
        handler.post(checker)
    }

    private fun insertComment() {
        val root = rootInActiveWindow ?: return

        if (root.packageName?.toString() != "com.zhiliaoapp.musically") {
            return
        }

        val clipboard = getSystemService(Context.CLIPBOARD_SERVICE)
                as ClipboardManager

        if (!clipboard.hasPrimaryClip()) return

        val clip = clipboard.primaryClip ?: return
        if (clip.itemCount == 0) return

        val comment = clip.getItemAt(0)
            .coerceToText(this).toString()

        if (comment.isBlank() || comment == lastInserted) return

        val field = findCommentField(root) ?: return

        val args = Bundle().apply {
            putCharSequence(
                AccessibilityNodeInfo.ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE,
                comment
            )
        }

        field.performAction(AccessibilityNodeInfo.ACTION_FOCUS)

        if (field.performAction(
                AccessibilityNodeInfo.ACTION_SET_TEXT,
                args
            )
        ) {
            lastInserted = comment
        }
    }

    private fun findCommentField(
        node: AccessibilityNodeInfo
    ): AccessibilityNodeInfo? {

        if (node.isEditable && node.isEnabled) return node

        for (i in 0 until node.childCount) {
            val child = node.getChild(i) ?: continue
            val result = findCommentField(child)
            if (result != null) return result
        }

        return null
    }

    override fun onAccessibilityEvent(event: android.view.accessibility.AccessibilityEvent?) {}

    override fun onInterrupt() {
        handler.removeCallbacks(checker)
    }

    override fun onDestroy() {
        handler.removeCallbacks(checker)
        super.onDestroy()
    }
}
