package cv.nhapesca.cliente

import android.content.Intent
import android.os.Bundle
import android.view.View
import cv.nhapesca.R
import cv.nhapesca.base.BaseActivity

/** C3 Fazer encomenda: "Enviar pedido" abre o C7. */
class FazerEncomendaActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_fazer_encomenda)
        configurarCabecalhoVoltar("Fazer encomenda")

        findViewById<View>(R.id.btn_enviar_pedido).setOnClickListener {
            startActivity(Intent(this, PedidoEnviadoActivity::class.java))
        }
    }
}
