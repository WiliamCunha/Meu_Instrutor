package com.example.myapplication.ui.util

fun cpfValido(cpf: String): Boolean {
    if (cpf.length != 11) return false
    if (cpf.all { it == cpf[0] }) return false

    fun calcularDigito(base: String): Int {
        var soma = 0
        var peso = base.length + 1
        for (c in base) {
            soma += (c.digitToInt() * peso--)
        }
        val resto = soma % 11
        return if (resto < 2) 0 else 11 - resto
    }

    val digito1 = calcularDigito(cpf.substring(0, 9))
    val digito2 = calcularDigito(cpf.substring(0, 10))

    return cpf[9].digitToInt() == digito1 &&
            cpf[10].digitToInt() == digito2
}
