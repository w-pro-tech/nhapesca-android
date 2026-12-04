package cv.nhapesca.cliente

import android.content.Intent
import android.os.Bundle
import android.view.View
import cv.nhapesca.R
import cv.nhapesca.base.BaseActivity

/**
 * C4 Pagamento. Escolhe-se um dos 4 métodos e "Pagar" segue o fluxo.
 *
 * DEMONSTRAÇÃO (sem API de pagamento): escolher "Cartão bancário" simula um pagamento
 * recusado e abre o C4b; qualquer outro método conclui e abre as encomendas (C6).
 * TODO (equipa): substituir esta simulação pelo resultado real do pagamento.
 */
class PagamentoActivity : BaseActivity() {

    /** Um método de pagamento: o cartão tocável, a bolinha e a caixa do ícone. */
    private class Metodo(val card: View, val radio: View, val icone: View)

    private var escolhido = R.id.pag_movel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pagamento)
        configurarCabecalhoVoltar("Pagamento")

        val metodos = mapOf(
            R.id.pag_movel to Metodo(find(R.id.pag_movel), find(R.id.radio_movel), find(R.id.icone_movel)),
            R.id.pag_cartao to Metodo(find(R.id.pag_cartao), find(R.id.radio_cartao), find(R.id.icone_cartao)),
            R.id.pag_transferencia to Metodo(find(R.id.pag_transferencia), find(R.id.radio_transferencia), find(R.id.icone_transferencia)),
            R.id.pag_dinheiro to Metodo(find(R.id.pag_dinheiro), find(R.id.radio_dinheiro), find(R.id.icone_dinheiro)),
        )
        metodos.forEach { (id, m) ->
            m.card.setOnClickListener { escolhido = id; marcar(metodos) }
        }

        findViewById<View>(R.id.btn_pagar).setOnClickListener {
            if (escolhido == R.id.pag_cartao) {
                startActivity(Intent(this, PagamentoRecusadoActivity::class.java))
            } else {
                startActivity(Intent(this, MinhasEncomendasActivity::class.java))
                finish()
            }
        }
    }

    private fun find(id: Int): View = findViewById(id)

    /** Destaca o método escolhido (contorno azul, bolinha cheia, ícone azul-claro). */
    private fun marcar(metodos: Map<Int, Metodo>) {
        metodos.forEach { (id, m) ->
            val ativo = id == escolhido
            m.card.setBackgroundResource(if (ativo) R.drawable.bg_pag_card_ativo else R.drawable.bg_pag_card)
            m.radio.setBackgroundResource(if (ativo) R.drawable.bg_radio_ativo else R.drawable.bg_radio)
            m.icone.setBackgroundResource(if (ativo) R.drawable.bg_pag_icone_ativo else R.drawable.bg_pag_icone)
        }
    }
}
