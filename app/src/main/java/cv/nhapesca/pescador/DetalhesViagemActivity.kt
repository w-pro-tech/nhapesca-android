package cv.nhapesca.pescador

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.LinearLayout
import android.widget.TextView
import cv.nhapesca.R
import cv.nhapesca.base.BaseActivity

/** Detalhes da viagem e das capturas (dados de demonstração das duas viagens do ecrã Viagens). */
class DetalhesViagemActivity : BaseActivity() {

    private class Captura(val especie: String, val kg: Int, val detalhe: String)

    private class Viagem(
        val codigo: String, val estado: String, val fundoEstado: Int, val corEstado: Int,
        val data: String, val barco: String, val matricula: String, val duracao: String,
        val zona: String, val capturas: List<Captura>,
    )

    private val viagens by lazy {
        listOf(
            Viagem("#VG-2026-083", "Em curso", R.drawable.bg_badge_azul, 0xFF3F51D6.toInt(),
                "21 Fev 2026", "Estrela do Mar", "Matrícula: SV-4029-A", "06:00 - 18:30",
                "Zona A — Canal de São Vicente",
                listOf(
                    Captura("Atum", 120, "Gelo picado · 08:45"),
                    Captura("Garoupa", 85, "Gelo picado · 10:20"),
                    Captura("Cavala", 50, "Gelo picado · 11:30"),
                    Captura("Dourado", 30, "Gelo picado · 12:10"),
                )),
            Viagem("#VG-2026-082", "Concluída", R.drawable.bg_badge_verde, getColor(R.color.verde),
                "18 Fev 2026", "Voz di povo", "Matrícula: SV-1108-B", "05:45 - 16:15",
                "Zona C — Baía das Gatas",
                listOf(
                    Captura("Atum", 110, "Gelo picado · 07:10"),
                    Captura("Cavala", 80, "Gelo picado · 09:40"),
                )),
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalhes_viagem)
        configurarCabecalhoVoltar("Detalhes da viagem")

        val viagem = viagens[intent.getIntExtra(EXTRA_INDICE, 0).coerceIn(0, viagens.lastIndex)]
        findViewById<TextView>(R.id.txt_codigo).text = viagem.codigo
        findViewById<TextView>(R.id.txt_estado).apply {
            text = viagem.estado
            setBackgroundResource(viagem.fundoEstado)
            setTextColor(viagem.corEstado)
        }
        findViewById<TextView>(R.id.txt_data).text = viagem.data
        findViewById<TextView>(R.id.txt_barco).text = viagem.barco
        findViewById<TextView>(R.id.txt_matricula).text = viagem.matricula
        findViewById<TextView>(R.id.txt_duracao).text = viagem.duracao
        findViewById<TextView>(R.id.txt_total).text = "${viagem.capturas.sumOf { captura -> captura.kg }} kg"
        findViewById<TextView>(R.id.txt_zona).text = viagem.zona
        findViewById<TextView>(R.id.txt_titulo_capturas).text = "Capturas (${viagem.capturas.size})"

        // Uma linha (item_captura) por captura.
        val lista = findViewById<LinearLayout>(R.id.lista_capturas)
        viagem.capturas.forEach { captura ->
            val linha = LayoutInflater.from(this).inflate(R.layout.item_captura, lista, false)
            linha.findViewById<TextView>(R.id.it_nome).text = captura.especie
            linha.findViewById<TextView>(R.id.it_kg).text = "${captura.kg} kg"
            linha.findViewById<TextView>(R.id.it_detalhe).text = captura.detalhe
            lista.addView(linha)
        }
    }

    companion object {
        private const val EXTRA_INDICE = "indice"

        /** Abre os detalhes da viagem 0 (Em curso) ou 1 (Concluída). */
        fun abrir(contexto: Context, indice: Int) {
            contexto.startActivity(
                Intent(contexto, DetalhesViagemActivity::class.java).putExtra(EXTRA_INDICE, indice)
            )
        }
    }
}
