package cv.nhapesca.vendedor

import android.os.Bundle
import cv.nhapesca.R

/** V10 Rastreabilidade. */
class RastrearVendedorActivity : VendedorBaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_rastrear)
        configurarCabecalho("Rastreabilidade", "NhaPesca - Mar de Cabo Verde")
        configurarBarraVendedor(RASTREAR)
    }
}
