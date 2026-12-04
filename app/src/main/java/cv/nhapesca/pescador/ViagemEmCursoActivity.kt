package cv.nhapesca.pescador

import android.content.Intent
import android.os.Bundle
import android.view.View
import cv.nhapesca.R
import cv.nhapesca.base.BaseActivity

/** P4 Viagem em curso: "Registar captura" abre o P5 e "Terminar viagem" o P4b. */
class ViagemEmCursoActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_viagem_em_curso)
        configurarCabecalhoVoltar("Viagem em curso")

        findViewById<View>(R.id.btn_registar_captura).setOnClickListener {
            startActivity(Intent(this, RegistarCapturaActivity::class.java))
        }
        findViewById<View>(R.id.btn_terminar_viagem).setOnClickListener {
            startActivity(Intent(this, TerminarViagemActivity::class.java))
        }
    }
}
