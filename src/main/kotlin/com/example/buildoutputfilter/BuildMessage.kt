package com.example.buildoutputfilter

enum class MessageType {
    ERROR, WARNING, INFO
}

data class BuildMessage(
    val type: MessageType,
    val text: String
)
