package com.example.buildoutputfilter

import com.intellij.openapi.application.ApplicationManager
import com.intellij.openapi.components.*

@Service
@State(name = "BuildOutputFilterSettings", storages = [Storage("build-output-filter.xml")])
class FilterSettings : PersistentStateComponent<FilterSettings.State> {
    
    data class State(
        var showErrors: Boolean = true,
        var showWarnings: Boolean = true,
        var showInfo: Boolean = true,
        var textFilter: String = "",
        var filterEnabled: Boolean = true
    )
    
    private var state = State()
    
    var showErrors: Boolean
        get() = state.showErrors
        set(value) { state.showErrors = value }
    
    var showWarnings: Boolean
        get() = state.showWarnings
        set(value) { state.showWarnings = value }
    
    var showInfo: Boolean
        get() = state.showInfo
        set(value) { state.showInfo = value }
    
    var textFilter: String
        get() = state.textFilter
        set(value) { state.textFilter = value }
    
    var filterEnabled: Boolean
        get() = state.filterEnabled
        set(value) { state.filterEnabled = value }
    
    override fun getState(): State = state
    
    override fun loadState(state: State) {
        this.state = state
    }
    
    companion object {
        fun getInstance(): FilterSettings {
            return ApplicationManager.getApplication().getService(FilterSettings::class.java)
        }
    }
}