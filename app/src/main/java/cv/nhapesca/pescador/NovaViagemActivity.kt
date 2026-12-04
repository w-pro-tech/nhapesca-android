package cv.nhapesca.pescador

import android.content.Intent
import android.os.Bundle
import android.view.View
import cv.nhapesca.R
import cv.nhapesca.base.BaseActivity

/** P3-1 Nova viagem: "Iniciar viagem" abre o P4. */
class NovaViagemActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_nova_viagem)
        configurarCabecalhoVoltar("Nova viagem")

        // Lógica (equipa): hora de partida (txt_partida) e tripulação com − / + (btn_menos, btn_mais).

        findViewById<View>(R.id.btn_iniciar_viagem).setOnClickListener {
            startActivity(Intent(this, ViagemEmCursoActivity::class.java))
            finish()
        }
    }
}
