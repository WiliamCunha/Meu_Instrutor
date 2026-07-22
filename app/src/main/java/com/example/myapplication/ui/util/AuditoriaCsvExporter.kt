package com.example.myapplication.ui.util

import android.content.Context
import android.net.Uri
import androidx.core.content.FileProvider
import com.example.myapplication.data.local.entity.AuditoriaProcessoCNHEntity
import java.io.File
import java.time.format.DateTimeFormatter

fun exportarAuditoriaCsv(
    context: Context,
    auditorias: List<AuditoriaProcessoCNHEntity>
): File {
    val file = File(
        context.getExternalFilesDir(null),
        "auditoria_processo.csv"
    )

    file.bufferedWriter().use { writer ->
        writer.appendLine("DataHora;Acao;EtapaAnterior;EtapaNova;Responsavel")

        auditorias.forEach { a ->
            writer.appendLine(
                "${a.dataHora};${a.acao};${a.etapaAnterior ?: ""};${a.etapaNova ?: ""};${a.responsavel}"
            )
        }
    }

    return file

}

fun exportarAuditoriaSegurancaCsv(
    context: Context,
    auditorias: List<AuditoriaProcessoCNHEntity>
): Uri {

    val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")
    val fileName = "auditoria_seguranca_${System.currentTimeMillis()}.csv"
    val file = File(context.cacheDir, fileName)

    file.bufferedWriter().use { writer ->
        writer.appendLine("Data;Responsável;Ação;Detalhe")

        auditorias.forEach { a ->
            writer.appendLine(
                "${a.dataHora.format(formatter)};" +
                        "${a.responsavel};" +
                        "${a.acao};" +
                        "${a.etapaNova ?: ""}"
            )
        }
    }

    return FileProvider.getUriForFile(
        context,
        "${context.packageName}.fileprovider",
        file
    )
}
