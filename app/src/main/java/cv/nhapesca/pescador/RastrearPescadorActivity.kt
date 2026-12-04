package cv.nhapesca.pescador

import android.os.Bundle
import cv.nhapesca.R

/** Rastrear do Pescador (usa o layout do C9). */
class RastrearPescadorActivity : PescadorBaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_rastrear)
        configurarCabecalho("Rastreabilidade", "NhaPesca - Mar de Cabo Verde")
        configurarBarraPescador(RASTREAR)
    }
}
