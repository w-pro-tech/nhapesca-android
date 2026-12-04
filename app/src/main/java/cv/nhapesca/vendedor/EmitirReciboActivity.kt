package cv.nhapesca.vendedor

import android.content.Intent
import android.os.Bundle
import android.view.View
import cv.nhapesca.R
import cv.nhapesca.base.BaseActivity

/** V7 Emitir recibo: "Emitir recibo" abre o V8. */
class EmitirReciboActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_emitir_recibo)
        configurarCabecalhoVoltar("Emitir recibo")

        findViewById<View>(R.id.btn_emitir_recibo).setOnClickListener { startActivity(Intent(this, ComprovativoActivity::class.java)) }
    }
}
