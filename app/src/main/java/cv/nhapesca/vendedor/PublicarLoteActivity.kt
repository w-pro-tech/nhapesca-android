package cv.nhapesca.vendedor

import android.os.Bundle
import android.view.View
import cv.nhapesca.R
import cv.nhapesca.base.BaseActivity

/** V2 Publicar lote: "Publicar" volta à lista de lotes (V1). */
class PublicarLoteActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_publicar_lote)
        configurarCabecalhoVoltar("Publicar lote")

        findViewById<View>(R.id.btn_publicar).setOnClickListener {
            finish()
        }
    }
}
