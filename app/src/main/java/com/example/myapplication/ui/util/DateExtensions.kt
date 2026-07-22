package com.example.myapplication.ui.util

import java.time.LocalDate
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

private val DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy")
private val DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")

fun LocalDate.formatarData(): String {
    return this.format(DATE_FORMATTER)
}

fun LocalDateTime.formatarDataHora(): String {
    return this.format(DATE_TIME_FORMATTER)
}
