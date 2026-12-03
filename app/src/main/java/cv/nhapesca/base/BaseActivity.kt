package cv.nhapesca.base

import android.content.Intent
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import cv.nhapesca.R

/** Um separador da barra inferior: texto, ícone e Activity de destino. */
data class Separador(val rotulo: String, val icone: Int, val destino: Class<*>)

/**
 * Base de todas as Activities da app.
 *
 * Convenção dos layouts (para esta classe funcionar):
 *  - a raiz tem o id "raiz";
 *  - o cabeçalho (opcional) é <include layout="@layout/header_app"/>;
 *  - a barra inferior (opcional) é <include layout="@layout/bottom_bar"/>;
 *  - sem cabeçalho, a primeira View pode ser uma faixa azul com o id "barra_estado".
 */
abstract class BaseActivity : AppCompatActivity() {

    /** Depois de definir o layout, ajusta as margens das barras do sistema. */
    override fun setContentView(layoutResID: Int) {
        super.setContentView(layoutResID)
        val raiz = findViewById<View>(R.id.raiz)
        val cabecalho = findViewById<View?>(R.id.cabecalho)
        val barra = findViewById<View?>(R.id.barra_inferior)
        val estado = findViewById<View?>(R.id.barra_estado)

        ViewCompat.setOnApplyWindowInsetsListener(raiz) { _, insets ->
            val sistema = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            // Por baixo da barra de estado fica sempre azul: o cabeçalho cresce, ou então
            // a faixa "barra_estado" (uma View azul) ocupa esse espaço; senão a raiz recua.
            if (cabecalho != null) cabecalho.updatePadding(top = sistema.top + dp(20))
            else if (estado != null) {
                estado.layoutParams.height = sistema.top
                estado.requestLayout()
            }
            else raiz.updatePadding(top = sistema.top)
            // A barra inferior (ou a raiz) recua para não ficar sob os botões do sistema.
            if (barra != null) barra.updatePadding(bottom = sistema.bottom)
            else raiz.updatePadding(bottom = sistema.bottom)
            insets
        }
    }

    /** Escreve título, subtítulo e (opcional) etiqueta de perfil no cabeçalho. */
    protected fun configurarCabecalho(titulo: String, subtitulo: String, perfil: String? = null) {
        findViewById<TextView>(R.id.cab_titulo).text = titulo
        findViewById<TextView>(R.id.cab_subtitulo).text = subtitulo
        findViewById<TextView>(R.id.cab_perfil).apply {
            text = perfil
            visibility = if (perfil == null) View.GONE else View.VISIBLE
        }
    }

    /** Cabeçalho dos ecrãs de detalhe (header_voltar): título e seta que fecha o ecrã. */
    protected fun configurarCabecalhoVoltar(titulo: String) {
        findViewById<TextView>(R.id.cab_titulo).text = titulo
        findViewById<View>(R.id.cab_voltar).setOnClickListener { finish() }
    }

    /**
     * Liga a barra inferior: [separadores] (até 5) e o índice do [selecionado].
     * Tocar num separador abre a Activity de destino, sem animação.
     */
    protected fun configurarBarra(separadores: List<Separador>, selecionado: Int) {
        val ids = listOf(R.id.tab_1, R.id.tab_2, R.id.tab_3, R.id.tab_4, R.id.tab_5)
        ids.forEachIndexed { i, id ->
            val item = findViewById<View>(id)
            if (i >= separadores.size) {
                item.visibility = View.GONE
                return@forEachIndexed
            }
            val s = separadores[i]
            val ativo = i == selecionado
            val cor = ContextCompat.getColor(this, if (ativo) R.color.azul else R.color.texto_suave)

            item.findViewById<ImageView>(R.id.tab_icone).apply {
                setImageResource(s.icone)
                setColorFilter(cor)
            }
            item.findViewById<TextView>(R.id.tab_rotulo).apply {
                text = s.rotulo
                setTextColor(cor)
            }
            item.findViewById<View>(R.id.tab_pilula)
                .setBackgroundResource(if (ativo) R.drawable.bg_tab_ativo else 0)

            item.setOnClickListener {
                if (!ativo) {
                    startActivity(Intent(this, s.destino).addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP))
                    overridePendingTransition(0, 0)
                }
            }
        }
    }

    /** Pinta o chip [ativo] de azul escuro e os restantes de branco (filtros). */
    protected fun selecionarChip(chips: List<TextView>, ativo: TextView) {
        chips.forEach { chip ->
            val este = chip == ativo
            chip.setBackgroundResource(if (este) R.drawable.bg_chip_ativo else R.drawable.bg_chip)
            chip.setTextColor(ContextCompat.getColor(this, if (este) R.color.white else R.color.texto))
        }
    }

    /** Abre outra Activity (atalho para o Intent explícito dado nas aulas). */
    protected fun abrir(destino: Class<*>, dados: Intent.() -> Unit = {}) {
        startActivity(Intent(this, destino).apply(dados))
    }

    /** Converte dp em píxeis. */
    protected fun dp(valor: Int): Int = (valor * resources.displayMetrics.density).toInt()
}
