package com.example.buildoutputfilter

import com.intellij.execution.filters.Filter
import com.intellij.execution.filters.HyperlinkInfo
import com.intellij.openapi.editor.colors.TextAttributesKey
import com.intellij.openapi.editor.markup.TextAttributes
import com.intellij.openapi.project.DumbAware
import java.awt.Color

class BuildOutputFilter : Filter, DumbAware {
    private val filterSettings = FilterSettings.getInstance()
    
    // Define a text attribute for filtered (dimmed) text
    private val filteredTextAttributes = TextAttributes().apply {
        foregroundColor = Color.LIGHT_GRAY
    }

    override fun applyFilter(line: String, entireLength: Int): Filter.Result? {
        // Check if filtering is enabled
        if (!filterSettings.filterEnabled) {
            return null // Show the line normally
        }

        if (!shouldShowLine(line)) {
            // Instead of hiding completely, dim the text
            val startOffset = entireLength - line.length - 1
            val endOffset = entireLength - 1
            
            return Filter.Result(
                startOffset,
                endOffset,
                null, // No hyperlink
                filteredTextAttributes
            )
        }
        
        return null // Show the line normally
    }

    private fun shouldShowLine(line: String): Boolean {
        val normalizedLine = line.trim().lowercase()
        
        // Detect message type more accurately
        val messageType = detectMessageType(normalizedLine)
        
        // Check message type filters
        when (messageType) {
            MessageType.ERROR -> if (!filterSettings.showErrors) return false
            MessageType.WARNING -> if (!filterSettings.showWarnings) return false
            MessageType.INFO -> if (!filterSettings.showInfo) return false
        }

        // Check text filter
        if (filterSettings.textFilter.isNotEmpty()) {
            if (!line.contains(filterSettings.textFilter, ignoreCase = true)) {
                return false
            }
        }

        return true
    }
    
    private fun detectMessageType(normalizedLine: String): MessageType {
        return when {
            normalizedLine.contains("error") || 
            normalizedLine.contains("failed") ||
            normalizedLine.contains("fatal") -> MessageType.ERROR
            
            normalizedLine.contains("warning") ||
            normalizedLine.contains("warn") ||
            normalizedLine.contains("deprecated") -> MessageType.WARNING
            
            else -> MessageType.INFO
        }
    }
}