package com.example.buildoutputfilter

import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.actionSystem.Toggleable

class ToggleFilterAction : AnAction(), Toggleable {
    private val filterSettings = FilterSettings.getInstance()
    
    override fun actionPerformed(e: AnActionEvent) {
        filterSettings.filterEnabled = !filterSettings.filterEnabled
        Toggleable.setSelected(e.presentation, filterSettings.filterEnabled)
    }
    
    override fun update(e: AnActionEvent) {
        super.update(e)
        Toggleable.setSelected(e.presentation, filterSettings.filterEnabled)
        e.presentation.text = if (filterSettings.filterEnabled) "Disable Filter" else "Enable Filter"
    }
}