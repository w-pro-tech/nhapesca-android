package cv.nhapesca.base

import cv.nhapesca.cliente.MercadoActivity
import cv.nhapesca.pescador.InicioPescadorActivity
import cv.nhapesca.vendedor.LotesActivity

/**
 * Os três perfis da app. Cada um tem o seu ecrã inicial.
 * O perfil escolhido viaja entre ecrãs como extra do Intent (chave [EXTRA]).
 */
enum class Perfil(val rotulo: String, val home: Class<*>) {
    PESCADOR("Pescador", InicioPescadorActivity::class.java),
    COMERCIANTE("Comerciante", LotesActivity::class.java),
    CLIENTE("Cliente", MercadoActivity::class.java);

    companion object {
        const val EXTRA = "perfil"
    }
}
