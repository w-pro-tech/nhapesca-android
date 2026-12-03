package cv.nhapesca.cliente

import android.os.Bundle
import cv.nhapesca.R
import cv.nhapesca.base.ligarRastreio

/** C9 Rastrear pescado (separador Rastrear). A lógica dos botões está em base/Rastreio.kt. */
class RastrearActivity : ClienteBaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_rastrear)
        configurarCabecalho("Rastreabilidade", "NhaPesca - Mar de Cabo Verde")
        configurarBarraCliente(RASTREAR)
        ligarRastreio()
    }
}
