package com.example.myapplication.ui.util

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.example.myapplication.R

object NotificacaoSeguranca {

    private const val CHANNEL_ID = "seguranca_alertas"
    private const val CHANNEL_NAME = "Alertas de Segurança"
    private const val NOTIFICATION_ID = 1001

    fun criarCanal(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                CHANNEL_NAME,
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Alertas de tentativas suspeitas de acesso"
            }

            val manager =
                context.getSystemService(Context.NOTIFICATION_SERVICE)
                        as NotificationManager

            manager.createNotificationChannel(channel)
        }
    }

    fun mostrarAlerta(context: Context) {

        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            // ✅ ÍCONE NATIVO DO ANDROID (sempre existe)
            .setSmallIcon(android.R.drawable.stat_sys_warning)
            .setContentTitle("⚠ Alerta de Segurança")
            .setContentText(
                "Múltiplas tentativas de acesso negado foram detectadas."
            )
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .build()

        NotificationManagerCompat
            .from(context)
            .notify(NOTIFICATION_ID, notification)
    }
}
