package com.example.myapplication.ui.util

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * TIPO: object
 * FINALIDADE: Utilitário de formatação de datas
 */
object DateUtils {

    private val formatter: SimpleDateFormat =
        SimpleDateFormat("dd/MM/yyyy HH:mm", Locale("pt", "BR"))

    fun format(timestamp: Long): String {
        return formatter.format(Date(timestamp))
    }
}
