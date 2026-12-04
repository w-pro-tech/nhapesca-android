package cv.nhapesca.pescador

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import cv.nhapesca.R

/**
 * P6 As minhas viagens (separador Viagens). "Tocar para ver N capturas" abre e fecha
 * a lista; "Nova viagem" abre o P3-1.
 */
class ViagensActivity : PescadorBaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_viagens)
        configurarCabecalho("Viagens", "NhaPesca - Registo Maritimo CV", "Histórico e Rastreio")
        configurarBarraPescador(VIAGENS)

        // Abrir e fechar a lista de capturas
        ligarExpansor(R.id.exp_1, R.id.lista_1)
        ligarExpansor(R.id.exp_2, R.id.lista_2)

        // Lógica (equipa): lista de viagens, pesquisa (campo_pesquisa) e filtro pelos chips.
        val chips = listOf(
            findViewById<TextView>(R.id.chip_todas),
            findViewById<TextView>(R.id.chip_em_curso),
            findViewById<TextView>(R.id.chip_concluidas),
        )
        chips.forEach { chip -> chip.setOnClickListener { selecionarChip(chips, chip) } }

        findViewById<View>(R.id.btn_nova_viagem).setOnClickListener { startActivity(Intent(this, NovaViagemActivity::class.java)) }
    }

    private fun ligarExpansor(idCabecalho: Int, idLista: Int) {
        val lista = findViewById<View>(idLista)
        findViewById<View>(idCabecalho).setOnClickListener {
            lista.visibility = if (lista.visibility == View.VISIBLE) View.GONE else View.VISIBLE
        }
    }
}
