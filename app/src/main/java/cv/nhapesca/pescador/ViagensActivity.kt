package cv.nhapesca.pescador

import android.content.Intent
import android.os.Bundle
import android.view.View
import cv.nhapesca.R

/** P6 As minhas viagens. */
class ViagensActivity : PescadorBaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_viagens)
        configurarCabecalho("Viagens", "NhaPesca - Registo Marítimo CV", "Histórico e Rastreio")
        configurarBarraPescador(VIAGENS)

        listOf(R.id.card_viagem_1 to 0, R.id.card_viagem_2 to 1).forEach { (id, indice) ->
            findViewById<View>(id).setOnClickListener { DetalhesViagemActivity.abrir(this, indice) }
        }

        findViewById<View>(R.id.btn_nova_viagem).setOnClickListener {
            startActivity(Intent(this, NovaViagemActivity::class.java))
        }
    }
}
