package cv.nhapesca.cliente

import android.content.Intent
import android.os.Bundle
import android.view.View
import cv.nhapesca.R
import cv.nhapesca.base.BaseActivity

/** C2 Detalhes do pescado: "Encomendar" abre o C3. */
class DetalhesPescadoActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalhes_pescado)
        configurarCabecalhoVoltar("Detalhes do Pescado")

        // Lógica (equipa): dados do lote e botões − / + da quantidade (btn_menos, btn_mais).

        findViewById<View>(R.id.btn_encomendar).setOnClickListener {
            startActivity(Intent(this, FazerEncomendaActivity::class.java))
        }
    }
}
