package cv.nhapesca.vendedor

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import cv.nhapesca.R
import cv.nhapesca.base.BaseActivity

/** V11 Rejeitar encomenda: "Confirmar rejeição" volta à lista de encomendas (V4). */
class RejeitarEncomendaActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_rejeitar_encomenda)
        configurarCabecalhoVoltar("Rejeitar encomenda")

        findViewById<View>(R.id.btn_confirmar_rejeicao).setOnClickListener {
            Toast.makeText(this, "Encomenda rejeitada", Toast.LENGTH_SHORT).show()
            // CLEAR_TOP fecha o V5 (se estiver na pilha) e deixa o V4 por cima.
            startActivity(Intent(this, EncomendasRecebidasActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP))
        }
    }
}
