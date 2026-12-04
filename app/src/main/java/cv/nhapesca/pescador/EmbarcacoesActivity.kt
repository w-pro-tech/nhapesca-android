package cv.nhapesca.pescador

import android.content.Intent
import android.os.Bundle
import android.view.View
import cv.nhapesca.R

/** P2 Embarcações. */
class EmbarcacoesActivity : PescadorBaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_embarcacoes)
        configurarCabecalho("Embarcações", "NhaPesca", "FROTA")
        configurarBarraPescador(BARCOS)

        listOf(R.id.card_1 to 0, R.id.btn_detalhes_1 to 0, R.id.card_2 to 1, R.id.btn_detalhes_2 to 1)
            .forEach { (id, indice) ->
                findViewById<View>(id).setOnClickListener { DetalhesEmbarcacaoActivity.abrir(this, indice) }
            }

        findViewById<View>(R.id.btn_registar_embarcacao).setOnClickListener {
            startActivity(Intent(this, RegistarEmbarcacaoActivity::class.java))
        }
    }
}
