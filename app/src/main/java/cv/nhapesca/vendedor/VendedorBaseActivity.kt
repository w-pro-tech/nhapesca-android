package cv.nhapesca.vendedor

import cv.nhapesca.R
import cv.nhapesca.base.BaseActivity
import cv.nhapesca.base.Separador

/**
 * Base dos ecrãs do Vendedor (Comerciante) que mostram a barra inferior
 * (Lotes, Pedidos, Vendas, Rastrear, Perfil).
 */
abstract class VendedorBaseActivity : BaseActivity() {

    private val separadores = listOf(
        Separador("Lotes", R.drawable.ic_lotes, LotesActivity::class.java),
        Separador("Pedidos", R.drawable.ic_pedidos, EncomendasRecebidasActivity::class.java),
        Separador("Vendas", R.drawable.ic_vendas, VendasActivity::class.java),
        Separador("Rastrear", R.drawable.ic_rastrear, RastrearVendedorActivity::class.java),
        Separador("Perfil", R.drawable.ic_perfil, PerfilVendedorActivity::class.java),
    )

    /** Liga a barra inferior; [selecionado] é o índice do separador desta Activity. */
    protected fun configurarBarraVendedor(selecionado: Int) = configurarBarra(separadores, selecionado)

    companion object {
        const val LOTES = 0
        const val PEDIDOS = 1
        const val VENDAS = 2
        const val RASTREAR = 3
        const val PERFIL = 4
    }
}
