package cv.nhapesca.cliente

import cv.nhapesca.R
import cv.nhapesca.base.BaseActivity
import cv.nhapesca.base.Separador

/**
 * Base dos ecrãs do Cliente que mostram a barra inferior
 * (Mercado, Pedidos, Rastrear, Perfil).
 */
abstract class ClienteBaseActivity : BaseActivity() {

    private val separadores = listOf(
        Separador("Mercado", R.drawable.ic_mercado, MercadoActivity::class.java),
        Separador("Pedidos", R.drawable.ic_pedidos, MinhasEncomendasActivity::class.java),
        Separador("Rastrear", R.drawable.ic_rastrear, RastrearActivity::class.java),
        Separador("Perfil", R.drawable.ic_perfil, PerfilClienteActivity::class.java),
    )

    /** Liga a barra inferior; [selecionado] é o índice do separador desta Activity. */
    protected fun configurarBarraCliente(selecionado: Int) = configurarBarra(separadores, selecionado)

    companion object {
        const val MERCADO = 0
        const val PEDIDOS = 1
        const val RASTREAR = 2
        const val PERFIL = 3
    }
}
