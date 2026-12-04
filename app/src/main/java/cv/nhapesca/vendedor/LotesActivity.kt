package cv.nhapesca.vendedor

import android.content.Intent
import android.os.Bundle
import android.view.View
import cv.nhapesca.R

/** V1 Lotes (separador Lotes): tocar num lote abre o V3; "+" abre o V2. */
class LotesActivity : VendedorBaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lotes)
        configurarCabecalho("NhaPesca", "Inicio", "Comerciante")
        configurarBarraVendedor(LOTES)

        listOf(R.id.card_lote_1, R.id.card_lote_2, R.id.card_lote_3).forEach { id ->
            findViewById<View>(id).setOnClickListener { startActivity(Intent(this, DetalhesLoteActivity::class.java)) }
        }
        findViewById<View>(R.id.btn_adicionar_lote).setOnClickListener { startActivity(Intent(this, PublicarLoteActivity::class.java)) }
    }
}
