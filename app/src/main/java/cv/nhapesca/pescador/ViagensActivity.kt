package cv.nhapesca.pescador

import android.content.Intent
import android.os.Bundle
import android.view.View
import cv.nhapesca.R

/** P6 As minhas viagens (separador Viagens): "Nova viagem" abre o P3-1. */
class ViagensActivity : PescadorBaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_viagens)
        configurarCabecalho("Viagens", "NhaPesca - Registo Marítimo CV", "Histórico e Rastreio")
        configurarBarraPescador(VIAGENS)

        findViewById<View>(R.id.btn_nova_viagem).setOnClickListener {
            startActivity(Intent(this, NovaViagemActivity::class.java))
        }
    }
}
