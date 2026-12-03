package cv.nhapesca.vendedor

import android.os.Bundle
import android.view.View
import android.widget.Toast
import cv.nhapesca.R
import cv.nhapesca.base.BaseActivity

/** V2 Publicar lote: "Publicar" volta à lista de lotes (V1). */
class PublicarLoteActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_publicar_lote)
        configurarCabecalhoVoltar("Publicar lote")

        // Lógica (equipa): capturas disponíveis (spinner_captura) e receita estimada
        // a partir da quantidade e do preço (campo_quantidade, campo_preco -> txt_conta, txt_receita).

        findViewById<View>(R.id.btn_publicar).setOnClickListener {
            Toast.makeText(this, "Lote publicado", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
