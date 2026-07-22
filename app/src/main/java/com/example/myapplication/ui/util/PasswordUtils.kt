package com.example.myapplication.util

import android.util.Patterns
import java.security.MessageDigest

object PasswordUtils {

    // 🔐 Gera hash SHA-256
    fun hashSenha(senha: String): String {
        val bytes = senha.toByteArray()
        val md = MessageDigest.getInstance("SHA-256")
        val digest = md.digest(bytes)
        return digest.joinToString("") { "%02x".format(it) }
    }

    // 🔎 Verifica senha digitada com hash salvo
    fun verificarSenha(senhaDigitada: String, senhaHashSalva: String): Boolean {
        return hashSenha(senhaDigitada) == senhaHashSalva
    }

    // 📧 Validação de email
    fun emailValido(email: String): Boolean {
        return Patterns.EMAIL_ADDRESS
            .matcher(email.trim())
            .matches()
    }

    // 🔐 Validação de força mínima da senha
    fun senhaValida(senha: String): Boolean {
        if (senha.length < 8) return false

        val temLetra = senha.any { it.isLetter() }
        val temNumero = senha.any { it.isDigit() }

        return temLetra && temNumero
    }
}
