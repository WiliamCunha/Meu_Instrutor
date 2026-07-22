package com.example.myapplication.ui.util

import android.content.Context
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import android.net.Uri
import androidx.core.content.FileProvider
import com.example.myapplication.data.local.entity.AuditoriaProcessoCNHEntity
import java.io.File

fun exportarAuditoriaPdf(
    context: Context,
    auditorias: List<AuditoriaProcessoCNHEntity>
): File {

    val pdf = PdfDocument()
    val paint = Paint().apply { textSize = 12f }

    val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create()
    val page = pdf.startPage(pageInfo)

    var y = 40

    page.canvas.drawText("Relatório de Auditoria do Processo", 40f, y.toFloat(), paint)
    y += 30

    auditorias.forEach { a ->
        page.canvas.drawText(
            "${a.dataHora} - ${a.acao} - ${a.responsavel}",
            40f,
            y.toFloat(),
            paint
        )
        y += 20
    }

    pdf.finishPage(page)

    val file = File(
        context.getExternalFilesDir(null),
        "auditoria_processo.pdf"
    )

    file.outputStream().use {
        pdf.writeTo(it)
    }

    pdf.close()
    return file
}
fun exportarAuditoriaSegurancaPdf(
    context: Context,
    auditorias: List<AuditoriaProcessoCNHEntity>
): Uri {

    val fileName = "auditoria_seguranca_${System.currentTimeMillis()}.pdf"
    val file = File(context.cacheDir, fileName)

    val document = PdfDocument()
    val paint = Paint()
    val titlePaint = Paint().apply {
        textSize = 16f
        isFakeBoldText = true
    }

    var pageNumber = 1
    var yPosition = 40f

    fun novaPagina(): PdfDocument.Page {
        val pageInfo = PdfDocument.PageInfo.Builder(595, 842, pageNumber).create()
        val page = document.startPage(pageInfo)
        yPosition = 40f

        page.canvas.drawText(
            "Auditoria de Segurança – Acessos Negados",
            40f,
            yPosition,
            titlePaint
        )

        yPosition += 30f
        pageNumber++
        return page
    }

    var page = novaPagina()

    auditorias.forEach { a ->

        if (yPosition > 800f) {
            document.finishPage(page)
            page = novaPagina()
        }

        page.canvas.drawText(
            "Data: ${a.dataHora}",
            40f,
            yPosition,
            paint
        )
        yPosition += 16f

        page.canvas.drawText(
            "Responsável: ${a.responsavel}",
            40f,
            yPosition,
            paint
        )
        yPosition += 16f

        page.canvas.drawText(
            "Ação: ${a.acao}",
            40f,
            yPosition,
            paint
        )
        yPosition += 16f

        page.canvas.drawText(
            "Detalhe: ${a.etapaNova ?: ""}",
            40f,
            yPosition,
            paint
        )
        yPosition += 24f
    }

    document.finishPage(page)

    file.outputStream().use {
        document.writeTo(it)
    }

    document.close()

    return FileProvider.getUriForFile(
        context,
        "${context.packageName}.fileprovider",
        file
    )
}
