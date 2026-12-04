package cv.nhapesca.pescador

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import cv.nhapesca.R
import cv.nhapesca.base.BaseActivity

/** Detalhes da embarcação (dados de demonstração das duas embarcações dos cartões). */
class DetalhesEmbarcacaoActivity : BaseActivity() {

    private class Barco(
        val nome: String, val tipo: String, val foto: Int,
        val estado: String, val fundoEstado: Int, val gps: String,
        val matricula: String, val comprimento: String, val lotacao: String,
        val capacidade: String, val porto: String,
    )

    private val barcos = listOf(
        Barco("Estrela do Mar", "BOTE TRADICIONAL", R.drawable.foto_barco_estrela,
            "●  No mar / Em viagem", R.drawable.bg_badge_azul_solido, "GPS Ativo - Transporte ON",
            "SV-4029-A", "7,5 m", "4 pescadores", "200 kg", "Santiago (Praia)"),
        Barco("Sodade", "EMBARCAÇÃO SEMI-INDUSTRIAL", R.drawable.foto_barco_sodade,
            "●  No cais / Disponível", R.drawable.bg_badge_verde_solido, "GPS em espera - no cais",
            "ST-2998-D", "12 m", "8 pescadores", "1.200 kg", "Santiago (Praia)"),
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalhes_embarcacao)
        configurarCabecalhoVoltar("Detalhes da embarcação")

        val barco = barcos[intent.getIntExtra(EXTRA_INDICE, 0).coerceIn(0, barcos.lastIndex)]
        findViewById<ImageView>(R.id.img_barco).setImageResource(barco.foto)
        findViewById<TextView>(R.id.txt_estado).apply { text = barco.estado; setBackgroundResource(barco.fundoEstado) }
        findViewById<TextView>(R.id.txt_tipo).text = barco.tipo
        findViewById<TextView>(R.id.txt_nome).text = barco.nome
        findViewById<TextView>(R.id.txt_matricula).text = barco.matricula
        findViewById<TextView>(R.id.txt_comprimento).text = barco.comprimento
        findViewById<TextView>(R.id.txt_lotacao).text = barco.lotacao
        findViewById<TextView>(R.id.txt_capacidade).text = barco.capacidade
        findViewById<TextView>(R.id.txt_porto).text = barco.porto
        findViewById<TextView>(R.id.txt_gps).text = barco.gps

        findViewById<android.view.View>(R.id.btn_nova_viagem).setOnClickListener {
            startActivity(Intent(this, NovaViagemActivity::class.java))
        }
    }

    companion object {
        private const val EXTRA_INDICE = "indice"

        /** Abre os detalhes da embarcação 0 (Estrela do Mar) ou 1 (Sodade). */
        fun abrir(contexto: Context, indice: Int) {
            contexto.startActivity(
                Intent(contexto, DetalhesEmbarcacaoActivity::class.java).putExtra(EXTRA_INDICE, indice)
            )
        }
    }
}
