package cv.nhapesca.vendedor

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import cv.nhapesca.R
import cv.nhapesca.base.BaseActivity

/** V7 Emitir recibo: "Emitir recibo" abre o V8. */
class EmitirReciboActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_emitir_recibo)
        configurarCabecalhoVoltar("Emitir recibo")

        // Lógica (equipa): itens do recibo, quantidade com − / + (btn_menos, btn_mais, txt_qtd),
        // subtotal (txt_subtotal) e remover item (btn_remover_item).

        findViewById<View>(R.id.btn_adicionar_especie).setOnClickListener {
            Toast.makeText(this, "Adicionar espécie: em breve", Toast.LENGTH_SHORT).show()
        }

        findViewById<View>(R.id.btn_emitir_recibo).setOnClickListener { startActivity(Intent(this, ComprovativoActivity::class.java)) }
    }
}
