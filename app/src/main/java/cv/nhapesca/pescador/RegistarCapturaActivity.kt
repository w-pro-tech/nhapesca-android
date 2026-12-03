package cv.nhapesca.pescador

import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import cv.nhapesca.R
import cv.nhapesca.base.BaseActivity

/**
 * P5 Registar captura: o método de conservação escolhe-se em três mosaicos
 * e "Guardar captura" volta ao ecrã anterior.
 */
class RegistarCapturaActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registar_captura)
        configurarCabecalhoVoltar("Registar captura")

        // Lógica (equipa): data da captura (txt_data_captura) e capacidade da embarcação
        // a partir do peso (campo_peso -> txt_carga, txt_percentagem, barra_carga, txt_livres).

        // Método de conservação (um mosaico de cada vez, só destaque visual)
        val mosaicos = listOf(R.id.tile_gelo, R.id.tile_salmoura, R.id.tile_congelador).map { findViewById<ViewGroup>(it) }
        mosaicos.forEach { m -> m.setOnClickListener { marcarMosaico(mosaicos, m) } }

        findViewById<View>(R.id.btn_guardar_captura).setOnClickListener {
            Toast.makeText(this, "Captura registada", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    /** O mosaico escolhido fica azul com ícone e texto brancos; os outros ficam claros. */
    private fun marcarMosaico(todos: List<ViewGroup>, ativo: ViewGroup) {
        todos.forEach { m ->
            val este = m == ativo
            val cor = ContextCompat.getColor(this, if (este) R.color.white else R.color.azul)
            m.setBackgroundResource(if (este) R.drawable.bg_tile_ativo else R.drawable.bg_tile)
            (m.getChildAt(0) as ImageView).setColorFilter(cor)
            (m.getChildAt(1) as TextView).setTextColor(cor)
        }
    }
}
