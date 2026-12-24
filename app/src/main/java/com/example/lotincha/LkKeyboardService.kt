package com.example.lotincha

import android.inputmethodservice.InputMethodService
import android.view.View
import android.widget.Button
import android.widget.LinearLayout

class LkKeyboardService : InputMethodService() {

    private var lkEnabled = false
    private lateinit var toggleBtn: Button

    override fun onCreateInputView(): View {
        val root = layoutInflater.inflate(R.layout.keyboard_view, null)
        toggleBtn = root.findViewById(R.id.btnToggleLk)
        val backspaceBtn: Button = root.findViewById(R.id.btnBackspace)
        val rowKeys: LinearLayout = root.findViewById(R.id.rowKeys)

        updateToggleText()
        toggleBtn.setOnClickListener {
            lkEnabled = !lkEnabled
            updateToggleText()
        }

        backspaceBtn.setOnClickListener {
            currentInputConnection?.deleteSurroundingText(1, 0)
        }

        val sampleKeys = listOf(
            "q","w","e","r","t","y","u","i","o","p",
            "a","s","d","f","g","h","j","k","l",
            "z","x","c","v","b","n","m","'"
        )
        sampleKeys.forEach { key ->
            val btn = Button(this).apply {
                text = key
                minWidth = 0
                minimumWidth = 0
                setPadding(16, 8, 16, 8)
                setOnClickListener { onKeyPressed(key[0]) }
            }
            rowKeys.addView(btn)
        }

        return root
    }

    private fun updateToggleText() {
        toggleBtn.text = if (lkEnabled) "L→K: ON" else "L→K: OFF"
    }

    private fun onKeyPressed(ch: Char) {
        val ic = currentInputConnection ?: return
        if (!lkEnabled) {
            ic.commitText(ch.toString(), 1)
            return
        }

        val before = ic.getTextBeforeCursor(1, 0)?.firstOrNull()
        val (deleteCount, replacement) = LatinToCyrillic.convertStep(before, ch)

        if (deleteCount > 0) {
            ic.deleteSurroundingText(deleteCount, 0)
        }
        ic.commitText(replacement, 1)
    }
}
