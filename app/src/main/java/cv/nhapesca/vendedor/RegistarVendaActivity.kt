package cv.nhapesca.vendedor

import android.content.Intent
import android.os.Bundle
import android.view.View
import cv.nhapesca.R
import cv.nhapesca.base.BaseActivity

/** V6 Registar venda: "Confirmar venda" abre o V7. */
class RegistarVendaActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registar_venda)
        configurarCabecalhoVoltar("Registar Venda")

        findViewById<View>(R.id.btn_confirmar_venda).setOnClickListener {
            startActivity(Intent(this, EmitirReciboActivity::class.java))
        }
    }
}
