package cv.nhapesca.cliente

import android.content.Intent
import android.os.Bundle
import android.view.View
import cv.nhapesca.R
import cv.nhapesca.base.BaseActivity

/** C5 Acompanhar entrega: "Confirmar receção" abre o C8. */
class AcompanharEntregaActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_acompanhar_entrega)
        configurarCabecalhoVoltar("Acompanhar")

        findViewById<View>(R.id.btn_confirmar_rececao).setOnClickListener {
            startActivity(Intent(this, EntregaRecebidaActivity::class.java))
        }
    }
}
