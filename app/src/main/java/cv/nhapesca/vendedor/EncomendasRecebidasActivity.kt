package cv.nhapesca.vendedor

import android.content.Intent
import android.os.Bundle
import android.view.View
import cv.nhapesca.R

/** V4 Encomendas recebidas (separador Pedidos): abre o V5 (detalhes) ou o V11 (rejeitar). */
class EncomendasRecebidasActivity : VendedorBaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_encomendas_recebidas)
        configurarCabecalho("Encomendas", "NhaPesca - Comerciante")
        configurarBarraVendedor(PEDIDOS)

        listOf(R.id.card_enc_1, R.id.card_enc_2, R.id.btn_aceitar_1, R.id.btn_aceitar_2).forEach { id ->
            findViewById<View>(id).setOnClickListener { startActivity(Intent(this, DetalhesEncomendaActivity::class.java)) }
        }
        listOf(R.id.btn_rejeitar_1, R.id.btn_rejeitar_2).forEach { id ->
            findViewById<View>(id).setOnClickListener { startActivity(Intent(this, RejeitarEncomendaActivity::class.java)) }
        }
    }
}
