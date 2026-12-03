package cv.nhapesca.vendedor

import android.os.Bundle
import cv.nhapesca.R
import cv.nhapesca.base.ligarRastreio

/** V10 Rastreabilidade (separador Rastrear). Mesmo layout do C9; a lógica está em base/Rastreio.kt. */
class RastrearVendedorActivity : VendedorBaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_rastrear)
        configurarCabecalho("Rastreabilidade", "NhaPesca - Mar de Cabo Verde")
        configurarBarraVendedor(RASTREAR)
        ligarRastreio()
    }
}
