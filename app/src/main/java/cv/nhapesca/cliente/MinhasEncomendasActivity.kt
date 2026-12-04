package cv.nhapesca.cliente

import android.graphics.Paint
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import cv.nhapesca.R

/**
 * C6 As minhas encomendas (separador Pedidos).
 * Tocar na encomenda "Em rota" abre o C5 e na "Concluída" o C8.
 */
class MinhasEncomendasActivity : ClienteBaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_minhas_encomendas)
        configurarCabecalho("Encomenda", "NhaPesca")
        configurarBarraCliente(PEDIDOS)

        // O preço da encomenda cancelada aparece riscado (não há atributo XML para isto).
        findViewById<TextView>(R.id.preco_riscado).apply {
            paintFlags = paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
        }

        findViewById<View>(R.id.enc_1).setOnClickListener { startActivity(Intent(this, AcompanharEntregaActivity::class.java)) }
        findViewById<View>(R.id.enc_2).setOnClickListener { startActivity(Intent(this, EntregaRecebidaActivity::class.java)) }

        // Lógica (equipa): lista de encomendas e filtro por estado pelos chips.
        val chips = listOf(
            findViewById<TextView>(R.id.chip_ativas),
            findViewById<TextView>(R.id.chip_concluidas),
            findViewById<TextView>(R.id.chip_canceladas),
        )
        chips.forEach { chip -> chip.setOnClickListener { selecionarChip(chips, chip) } }
    }
}
