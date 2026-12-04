package cv.nhapesca.vendedor

import android.os.Bundle
import android.widget.EditText
import cv.nhapesca.R
import cv.nhapesca.base.ResultadoRastreioActivity

/** V10 Rastreabilidade. */
class RastrearVendedorActivity : VendedorBaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_rastrear)
        configurarCabecalho("Rastreabilidade", "NhaPesca - Mar de Cabo Verde")
        configurarBarraVendedor(RASTREAR)

        val campo = findViewById<EditText>(R.id.campo_lote)
        findViewById<android.view.View>(R.id.btn_consultar).setOnClickListener {
            ResultadoRastreioActivity.abrir(this, campo.text.toString())
        }
        findViewById<android.view.View>(R.id.card_recente).setOnClickListener {
            ResultadoRastreioActivity.abrir(this, ResultadoRastreioActivity.CODIGO_PADRAO)
        }
    }
}
