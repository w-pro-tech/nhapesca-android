package cv.nhapesca.pescador

import android.os.Bundle
import cv.nhapesca.R
import cv.nhapesca.base.ligarRastreio

/**
 * Separador Rastrear da barra do Pescador. Não há maquete própria: reutiliza o layout do C9
 * (activity_rastrear), só com a barra do Pescador.
 */
class RastrearPescadorActivity : PescadorBaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_rastrear)
        configurarCabecalho("Rastreabilidade", "NhaPesca - Mar de Cabo Verde")
        configurarBarraPescador(RASTREAR)
        ligarRastreio()
    }
}
