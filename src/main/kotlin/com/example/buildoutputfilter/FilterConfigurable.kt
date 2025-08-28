package com.example.buildoutputfilter

import com.intellij.openapi.options.Configurable
import com.intellij.ui.components.JBCheckBox
import com.intellij.ui.components.JBTextField
import javax.swing.*

class FilterConfigurable : Configurable {
    private val settings = FilterSettings.getInstance()
    private var panel: JPanel? = null
    
    private val showErrorsCheckBox = JBCheckBox("Show Errors")
    private val showWarningsCheckBox = JBCheckBox("Show Warnings")
    private val showInfoCheckBox = JBCheckBox("Show Info")
    private val textFilterField = JBTextField()
    
    override fun getDisplayName(): String = "Build Output Filter"
    
    override fun createComponent(): JComponent {
        panel = JPanel()
        panel!!.layout = BoxLayout(panel, BoxLayout.Y_AXIS)
        
        panel!!.add(JLabel("Message Types:"))
        panel!!.add(showErrorsCheckBox)
        panel!!.add(showWarningsCheckBox)
        panel!!.add(showInfoCheckBox)
        
        panel!!.add(Box.createVerticalStrut(10))
        panel!!.add(JLabel("Text Filter (case-insensitive):"))
        panel!!.add(textFilterField)
        
        return panel!!
    }
    
    override fun isModified(): Boolean {
        return showErrorsCheckBox.isSelected != settings.showErrors ||
               showWarningsCheckBox.isSelected != settings.showWarnings ||
               showInfoCheckBox.isSelected != settings.showInfo ||
               textFilterField.text != settings.textFilter
    }
    
    override fun apply() {
        settings.showErrors = showErrorsCheckBox.isSelected
        settings.showWarnings = showWarningsCheckBox.isSelected
        settings.showInfo = showInfoCheckBox.isSelected
        settings.textFilter = textFilterField.text
    }
    
    override fun reset() {
        showErrorsCheckBox.isSelected = settings.showErrors
        showWarningsCheckBox.isSelected = settings.showWarnings
        showInfoCheckBox.isSelected = settings.showInfo
        textFilterField.text = settings.textFilter
    }
}