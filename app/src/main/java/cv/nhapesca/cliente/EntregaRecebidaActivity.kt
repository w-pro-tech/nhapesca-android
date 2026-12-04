package cv.nhapesca.cliente

import android.content.Intent
import android.os.Bundle
import android.view.View
import cv.nhapesca.R
import cv.nhapesca.base.BaseActivity

/** C8 Entrega recebida. */
class EntregaRecebidaActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_entrega_recebida)
        configurarCabecalhoVoltar("Entrega recebida")

        findViewById<View>(R.id.btn_explorar).setOnClickListener {
            startActivity(Intent(this, MercadoActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP))
        }
    }
}
