package cv.nhapesca.vendedor

import android.os.Bundle
import cv.nhapesca.R

/** V3 Detalhes do lote: ecrã de leitura, com a barra inferior do Vendedor (Lotes ativo). */
class DetalhesLoteActivity : VendedorBaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalhes_lote)
        configurarCabecalhoVoltar("Detalhes do lote")
        configurarBarraVendedor(LOTES)
    }
}
