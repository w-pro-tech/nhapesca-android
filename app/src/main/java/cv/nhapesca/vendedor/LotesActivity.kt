package cv.nhapesca.vendedor

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import cv.nhapesca.R

/** V1 Os meus lotes (separador Lotes): tocar num lote abre o V3 e "Adicionar lote" abre o V2. */
class LotesActivity : VendedorBaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lotes)
        configurarCabecalho("NhaPesca", "Inicio", "Comerciante")
        configurarBarraVendedor(LOTES)

        listOf(R.id.card_lote_1, R.id.card_lote_2, R.id.card_lote_3).forEach { id ->
            findViewById<View>(id).setOnClickListener { startActivity(Intent(this, DetalhesLoteActivity::class.java)) }
        }

        // Lógica (equipa): lista de lotes, pesquisa (campo_pesquisa) e filtro pelos chips.
        val chips = listOf(
            findViewById<TextView>(R.id.chip_todas),
            findViewById<TextView>(R.id.chip_disponiveis),
            findViewById<TextView>(R.id.chip_reservados),
        )
        chips.forEach { chip -> chip.setOnClickListener { selecionarChip(chips, chip) } }

        findViewById<View>(R.id.btn_adicionar_lote).setOnClickListener { startActivity(Intent(this, PublicarLoteActivity::class.java)) }
    }
}
