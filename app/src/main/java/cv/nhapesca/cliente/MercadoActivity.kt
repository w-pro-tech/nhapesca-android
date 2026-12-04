package cv.nhapesca.cliente

import android.content.Intent
import android.os.Bundle
import android.view.View
import cv.nhapesca.R

/** C1 Mercado (separador Mercado): "Ver lote" abre o C2. */
class MercadoActivity : ClienteBaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_mercado)
        configurarCabecalho("Mercado", "NhaPesca - Início", "Cliente")
        configurarBarraCliente(MERCADO)

        findViewById<View>(R.id.btn_ver_1).setOnClickListener { startActivity(Intent(this, DetalhesPescadoActivity::class.java)) }
        findViewById<View>(R.id.btn_ver_2).setOnClickListener { startActivity(Intent(this, DetalhesPescadoActivity::class.java)) }
    }
}
