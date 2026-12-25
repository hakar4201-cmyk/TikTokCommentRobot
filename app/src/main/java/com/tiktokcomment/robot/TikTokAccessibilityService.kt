
package com.tiktokcomment.robot

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context

class TikTokAccessibilityService : AccessibilityService() {

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event == null) return

        val clipboard = getSystemService(Context.CLIPBOARD_SERVICE)
                as ClipboardManager

        if (!clipboard.hasPrimaryClip()) return

        val clip = clipboard.primaryClip ?: return
        if (clip.itemCount == 0) return

        val comment = clip.getItemAt(0).coerceToText(this).toString()
        if (comment.isBlank()) return

        val root = rootInActiveWindow ?: return
        val editText = findCommentField(root) ?: return

        if (editText.text?.toString() == comment) return

        editText.performAction(
            AccessibilityNodeInfo.ACTION_FOCUS
        )

        editText.performAction(
            AccessibilityNodeInfo.ACTION_SET_TEXT,
            android.os.Bundle().apply {
                putCharSequence(
                    AccessibilityNodeInfo.ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE,
                    comment
                )
            }
        )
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

    override fun onInterrupt() {}
}
