package cv.nhapesca.vendedor

import android.content.Intent
import android.os.Bundle
import android.view.View
import cv.nhapesca.R
import cv.nhapesca.base.BaseActivity

/** V8 Comprovativo: "Concluir" abre o registo de vendas (V9) e limpa os ecrãs da venda. */
class ComprovativoActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_comprovativo)
        configurarCabecalhoVoltar("Comprovativo")

        findViewById<View>(R.id.btn_concluir).setOnClickListener {
            startActivity(Intent(this, VendasActivity::class.java).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
            })
        }
    }
}
