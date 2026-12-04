package cv.nhapesca.vendedor

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import cv.nhapesca.R

/** V9 Registo de vendas (separador Vendas): tocar numa venda abre o comprovativo (V8). */
class VendasActivity : VendedorBaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_vendas)
        configurarCabecalho("Vendas", "NhaPesca - Comerciante")
        configurarBarraVendedor(VENDAS)

        listOf(R.id.card_venda_1, R.id.card_venda_2, R.id.card_venda_3, R.id.card_venda_4).forEach { id ->
            findViewById<View>(id).setOnClickListener { startActivity(Intent(this, ComprovativoActivity::class.java)) }
        }

        // Lógica (equipa): lista de vendas, filtro por estado pelos chips e ordenação.
        val chips = listOf(
            findViewById<TextView>(R.id.chip_todas),
            findViewById<TextView>(R.id.chip_pagas),
            findViewById<TextView>(R.id.chip_pendentes),
            findViewById<TextView>(R.id.chip_falhadas),
        )
        chips.forEach { chip -> chip.setOnClickListener { selecionarChip(chips, chip) } }

        findViewById<View>(R.id.btn_ordenar).setOnClickListener {
            Toast.makeText(this, "Ordenar: em breve", Toast.LENGTH_SHORT).show()
        }
    }
}
