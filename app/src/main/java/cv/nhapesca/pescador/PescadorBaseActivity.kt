package cv.nhapesca.pescador

import cv.nhapesca.R
import cv.nhapesca.base.BaseActivity
import cv.nhapesca.base.Separador

/**
 * Base dos ecrãs do Pescador que mostram a barra inferior
 * (Início, Viagens, Barcos, Rastrear, Perfil).
 */
abstract class PescadorBaseActivity : BaseActivity() {

    private val separadores = listOf(
        Separador("Início", R.drawable.ic_inicio, InicioPescadorActivity::class.java),
        Separador("Viagens", R.drawable.ic_viagens, ViagensActivity::class.java),
        Separador("Barcos", R.drawable.ic_barcos, EmbarcacoesActivity::class.java),
        Separador("Rastrear", R.drawable.ic_rastrear, RastrearPescadorActivity::class.java),
        Separador("Perfil", R.drawable.ic_perfil, PerfilPescadorActivity::class.java),
    )

    /** Liga a barra inferior; [selecionado] é o índice do separador desta Activity. */
    protected fun configurarBarraPescador(selecionado: Int) = configurarBarra(separadores, selecionado)

    companion object {
        const val INICIO = 0
        const val VIAGENS = 1
        const val BARCOS = 2
        const val RASTREAR = 3
        const val PERFIL = 4
    }
}
