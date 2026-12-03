package cv.nhapesca.pescador

import android.os.Bundle
import android.view.View
import android.widget.Toast
import cv.nhapesca.R
import cv.nhapesca.base.BaseActivity

/** P3 Registar embarcação: "Guardar" (ainda sem API) avisa e volta ao P2. */
class RegistarEmbarcacaoActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registar_embarcacao)
        configurarCabecalhoVoltar("Registar Embarcação")

        findViewById<View>(R.id.btn_guardar).setOnClickListener {
            Toast.makeText(this, "Embarcação guardada", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
