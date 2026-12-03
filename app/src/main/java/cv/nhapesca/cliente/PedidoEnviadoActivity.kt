package cv.nhapesca.cliente

import android.os.Bundle
import android.view.View
import cv.nhapesca.R
import cv.nhapesca.base.BaseActivity

/** C7 Pedido enviado: "Fazer pagamento" abre o C4; "Cancelar" volta às encomendas (C6). */
class PedidoEnviadoActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pedido_enviado)
        configurarCabecalhoVoltar("Pedido enviado")

        findViewById<View>(R.id.btn_fazer_pagamento).setOnClickListener {
            abrir(PagamentoActivity::class.java)
        }
        findViewById<View>(R.id.btn_cancelar).setOnClickListener {
            abrir(MinhasEncomendasActivity::class.java)
            finish()
        }
    }
}
