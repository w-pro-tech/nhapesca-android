package cv.nhapesca.pescador

import android.os.Bundle
import android.view.View
import cv.nhapesca.R
import cv.nhapesca.base.BaseActivity

/** P5 Registar captura: "Guardar captura" volta ao ecrã anterior. */
class RegistarCapturaActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registar_captura)
        configurarCabecalhoVoltar("Registar captura")

        findViewById<View>(R.id.btn_guardar_captura).setOnClickListener { finish() }
    }
}
