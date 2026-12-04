package cv.nhapesca.base

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import cv.nhapesca.R

/** Resultado da rastreabilidade de um lote. Partilhado pelos perfis (dados de demonstração). */
class ResultadoRastreioActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resultado_rastreio)
        configurarCabecalhoVoltar("Rastreabilidade")

        findViewById<TextView>(R.id.txt_codigo).text = intent.getStringExtra(EXTRA_CODIGO) ?: CODIGO_PADRAO
        findViewById<android.view.View>(R.id.btn_nova_consulta).setOnClickListener { finish() }
    }

    companion object {
        private const val EXTRA_CODIGO = "codigo"
        const val CODIGO_PADRAO = "LOTE-2026-0412"

        /** Abre o resultado; sem código (campo vazio) usa o lote de demonstração. */
        fun abrir(contexto: Context, codigo: String) {
            contexto.startActivity(
                Intent(contexto, ResultadoRastreioActivity::class.java)
                    .putExtra(EXTRA_CODIGO, codigo.trim().ifEmpty { CODIGO_PADRAO })
            )
        }
    }
}
