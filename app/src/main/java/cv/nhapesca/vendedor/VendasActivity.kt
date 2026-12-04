package cv.nhapesca.vendedor

import android.content.Intent
import android.os.Bundle
import android.view.View
import cv.nhapesca.R

/** V9 Registo de vendas. */
class VendasActivity : VendedorBaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_vendas)
        configurarCabecalho("Vendas", "NhaPesca - Comerciante")
        configurarBarraVendedor(VENDAS)

        listOf(R.id.card_venda_1, R.id.card_venda_2, R.id.card_venda_3, R.id.card_venda_4).forEach { idCartao ->
            findViewById<View>(idCartao).setOnClickListener { startActivity(Intent(this, ComprovativoActivity::class.java)) }
        }
    }
}
