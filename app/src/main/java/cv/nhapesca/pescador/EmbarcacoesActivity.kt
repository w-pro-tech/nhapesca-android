package cv.nhapesca.pescador

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import cv.nhapesca.R

/** P2 Embarcações (separador Barcos): "Registar embarcação" abre o P3. */
class EmbarcacoesActivity : PescadorBaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_embarcacoes)
        configurarCabecalho("Embarcações", "NhaPesca", "FROTA")
        configurarBarraPescador(BARCOS)

        // Lógica (equipa): lista de embarcações e filtro por estado pelos chips.
        val chips = listOf(
            findViewById<TextView>(R.id.chip_todas),
            findViewById<TextView>(R.id.chip_no_mar),
            findViewById<TextView>(R.id.chip_no_cais),
            findViewById<TextView>(R.id.chip_manutencao),
        )
        chips.forEach { chip -> chip.setOnClickListener { selecionarChip(chips, chip) } }

        listOf(R.id.btn_detalhes_1, R.id.btn_detalhes_2, R.id.btn_detalhes_3).forEach { id ->
            findViewById<View>(id).setOnClickListener {
                Toast.makeText(this, "Detalhes da embarcação: em breve", Toast.LENGTH_SHORT).show()
            }
        }

        findViewById<View>(R.id.btn_registar_embarcacao).setOnClickListener {
            startActivity(Intent(this, RegistarEmbarcacaoActivity::class.java))
        }
    }
}
