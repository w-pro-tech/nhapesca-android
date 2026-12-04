package cv.nhapesca.pescador

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import cv.nhapesca.R
import cv.nhapesca.base.BaseActivity

/** P4b Terminar viagem: "Confirmar chegada" volta ao P1; "Continuar viagem" regressa ao P4. */
class TerminarViagemActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_terminar_viagem)
        configurarCabecalhoVoltar("Terminar viagem")

        // Lógica (equipa): hora de chegada (txt_chegada).

        findViewById<View>(R.id.btn_confirmar_chegada).setOnClickListener {
            Toast.makeText(this, "Viagem terminada", Toast.LENGTH_SHORT).show()
            // CLEAR_TOP apaga o P4 e os ecrãs acima do P1 na pilha.
            startActivity(Intent(this, InicioPescadorActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP))
        }
        findViewById<View>(R.id.btn_continuar).setOnClickListener { finish() }
    }
}
