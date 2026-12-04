package cv.nhapesca.vendedor

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.core.content.ContextCompat
import cv.nhapesca.R
import cv.nhapesca.base.BaseActivity

/** V6 Registar venda: escolhe-se a forma de pagamento e "Confirmar venda" abre o V7. */
class RegistarVendaActivity : BaseActivity() {

    /** Uma forma de pagamento: o cartão, a bolinha e a caixa do ícone (com o ícone lá dentro). */
    private class Forma(val card: View, val radio: View, val icone: ViewGroup)

    private var escolhida = R.id.pag_dinheiro

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registar_venda)
        configurarCabecalhoVoltar("Registar Venda")

        val formas = mapOf(
            R.id.pag_dinheiro to Forma(find(R.id.pag_dinheiro), find(R.id.radio_dinheiro), find(R.id.icone_dinheiro) as ViewGroup),
            R.id.pag_transferencia to Forma(find(R.id.pag_transferencia), find(R.id.radio_transferencia), find(R.id.icone_transferencia) as ViewGroup),
            R.id.pag_cartao to Forma(find(R.id.pag_cartao), find(R.id.radio_cartao), find(R.id.icone_cartao) as ViewGroup),
            R.id.pag_movel to Forma(find(R.id.pag_movel), find(R.id.radio_movel), find(R.id.icone_movel) as ViewGroup),
        )
        formas.forEach { (id, f) -> f.card.setOnClickListener { escolhida = id; marcar(formas) } }

        findViewById<View>(R.id.btn_confirmar_venda).setOnClickListener { startActivity(Intent(this, EmitirReciboActivity::class.java)) }
    }

    private fun find(id: Int): View = findViewById(id)

    /** Contorno azul-escuro no cartão, bolinha cheia e ícone branco sobre azul na forma escolhida. */
    private fun marcar(formas: Map<Int, Forma>) {
        formas.forEach { (id, f) ->
            val ativa = id == escolhida
            f.card.setBackgroundResource(if (ativa) R.drawable.bg_pag_card_navy else R.drawable.bg_pag_card)
            f.radio.setBackgroundResource(if (ativa) R.drawable.bg_radio_ativo else R.drawable.bg_radio)
            f.icone.setBackgroundResource(if (ativa) R.drawable.bg_perfil_icone_ativo else R.drawable.bg_pag_icone)
            (f.icone.getChildAt(0) as ImageView).setColorFilter(
                ContextCompat.getColor(this, if (ativa) R.color.white else R.color.texto_suave))
        }
    }
}
