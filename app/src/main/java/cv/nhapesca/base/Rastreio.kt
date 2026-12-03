package cv.nhapesca.base

import android.app.Activity
import android.view.View
import android.widget.EditText
import android.widget.Toast
import cv.nhapesca.R

/**
 * Liga os botões do ecrã de rastreio (layout activity_rastrear), partilhado por vários perfis.
 * A consulta ainda não tem ecrã de resultado, por isso mostra um aviso.
 */
fun Activity.ligarRastreio() {
    val campo = findViewById<EditText>(R.id.campo_lote)
    findViewById<View>(R.id.btn_limpar_campo).setOnClickListener { campo.text.clear() }

    fun consultar(codigo: String) {
        val texto = if (codigo.isBlank()) "Escreva o código do lote" else "Consulta do lote $codigo: em breve"
        Toast.makeText(this, texto, Toast.LENGTH_SHORT).show()
    }
    findViewById<View>(R.id.btn_consultar).setOnClickListener { consultar(campo.text.toString()) }
    findViewById<View>(R.id.card_recente).setOnClickListener { consultar("LOTE-2026-0412") }

    // "Limpar" apaga o histórico de consultas recentes.
    findViewById<View>(R.id.btn_limpar).setOnClickListener {
        findViewById<View>(R.id.card_recente).visibility = View.GONE
    }
}
