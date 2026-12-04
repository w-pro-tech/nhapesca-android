package cv.nhapesca.vendedor

import android.content.Intent
import android.os.Bundle
import android.view.View
import cv.nhapesca.R
import cv.nhapesca.base.BaseActivity

/** V5 Detalhes da encomenda: "Registar venda" abre o V6 e "Rejeitar encomenda" o V11. */
class DetalhesEncomendaActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalhes_encomenda)
        configurarCabecalhoVoltar("Detalhes da encomenda")

        findViewById<View>(R.id.btn_registar_venda).setOnClickListener { startActivity(Intent(this, RegistarVendaActivity::class.java)) }
        findViewById<View>(R.id.btn_rejeitar).setOnClickListener { startActivity(Intent(this, RejeitarEncomendaActivity::class.java)) }
    }
}
