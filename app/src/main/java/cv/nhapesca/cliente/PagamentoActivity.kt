package cv.nhapesca.cliente

import android.content.Intent
import android.os.Bundle
import android.view.View
import cv.nhapesca.R
import cv.nhapesca.base.BaseActivity

/** C4 Pagamento: "Pagar" abre o C4b (pagamento não concluído). */
class PagamentoActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pagamento)
        configurarCabecalhoVoltar("Pagamento")

        findViewById<View>(R.id.btn_pagar).setOnClickListener {
            startActivity(Intent(this, PagamentoRecusadoActivity::class.java))
        }
    }
}
