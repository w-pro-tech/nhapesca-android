package cv.nhapesca.pescador

import android.content.Intent
import android.os.Bundle
import android.view.View
import cv.nhapesca.R

/** P2 Embarcações (separador Barcos): "Registar embarcação" abre o P3. */
class EmbarcacoesActivity : PescadorBaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_embarcacoes)
        configurarCabecalho("Embarcações", "NhaPesca", "FROTA")
        configurarBarraPescador(BARCOS)

        findViewById<View>(R.id.btn_registar_embarcacao).setOnClickListener {
            startActivity(Intent(this, RegistarEmbarcacaoActivity::class.java))
        }
    }
}
