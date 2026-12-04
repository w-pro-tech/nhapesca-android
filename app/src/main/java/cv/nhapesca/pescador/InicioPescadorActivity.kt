package cv.nhapesca.pescador

import android.content.Intent
import android.os.Bundle
import android.view.View
import cv.nhapesca.R

/** P1 Início Pescador. */
class InicioPescadorActivity : PescadorBaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_inicio_pescador)
        configurarCabecalho("NhaPesca", "Inicio Pescador")
        configurarBarraPescador(INICIO)

        findViewById<View>(R.id.btn_ver_viagem).setOnClickListener { startActivity(Intent(this, ViagemEmCursoActivity::class.java)) }
        findViewById<View>(R.id.btn_registar_captura).setOnClickListener { startActivity(Intent(this, RegistarCapturaActivity::class.java)) }
    }
}
