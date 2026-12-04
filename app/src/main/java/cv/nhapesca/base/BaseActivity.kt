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

    protected fun configurarCabecalho(titulo: String, subtitulo: String, perfil: String? = null) {
        findViewById<TextView>(R.id.cab_titulo).text = titulo
        findViewById<TextView>(R.id.cab_subtitulo).text = subtitulo
        findViewById<TextView>(R.id.cab_perfil).apply {
            text = perfil
            visibility = if (perfil == null) View.GONE else View.VISIBLE
        }
    }

    protected fun configurarCabecalhoVoltar(titulo: String) {
        findViewById<TextView>(R.id.cab_titulo).text = titulo
        findViewById<View>(R.id.cab_voltar).setOnClickListener { finish() }
    }

    protected fun configurarBarra(separadores: List<Separador>, selecionado: Int) {
        val idsSeparadores = listOf(R.id.tab_1, R.id.tab_2, R.id.tab_3, R.id.tab_4, R.id.tab_5)
        idsSeparadores.forEachIndexed { posicao, idSeparador ->
            val item = findViewById<View>(idSeparador)
            if (posicao >= separadores.size) {
                item.visibility = View.GONE
                return@forEachIndexed
            }
            val separador = separadores[posicao]
            val ativo = posicao == selecionado
            val cor = ContextCompat.getColor(this, if (ativo) R.color.azul else R.color.texto_suave)

            item.findViewById<ImageView>(R.id.tab_icone).apply {
                setImageResource(separador.icone)
                setColorFilter(cor)
            }
            item.findViewById<TextView>(R.id.tab_rotulo).apply {
                text = separador.rotulo
                setTextColor(cor)
            }
            item.findViewById<View>(R.id.tab_pilula)
                .setBackgroundResource(if (ativo) R.drawable.bg_tab_ativo else 0)

            item.setOnClickListener {
                if (!ativo) {
                    startActivity(Intent(this, separador.destino).addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP))
                    overridePendingTransition(0, 0)
                }
            }
        }
    }

    protected fun dp(valor: Int): Int = (valor * resources.displayMetrics.density).toInt()
}
