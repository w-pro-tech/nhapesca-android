package cv.nhapesca.cliente

import android.content.Intent
import android.os.Bundle
import android.view.View
import cv.nhapesca.R

/**
 * C4b Pagamento não concluído (separador Pedidos).
 * "Tentar novamente" volta ao C4; "Pagar na entrega" e "Cancelar" seguem para o C6.
 */
class PagamentoRecusadoActivity : ClienteBaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pagamento_recusado)
        configurarCabecalhoVoltar("Pagamento")
        configurarBarraCliente(PEDIDOS)

        findViewById<View>(R.id.btn_tentar).setOnClickListener { finish() } // regressa ao C4
        findViewById<View>(R.id.btn_pagar_entrega).setOnClickListener { irParaEncomendas() }
        findViewById<View>(R.id.btn_cancelar).setOnClickListener { irParaEncomendas() }
    }

    private fun irParaEncomendas() {
        startActivity(Intent(this, MinhasEncomendasActivity::class.java))
        finish()
    }
}
