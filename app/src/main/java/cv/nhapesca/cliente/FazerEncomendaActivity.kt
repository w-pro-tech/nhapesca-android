package cv.nhapesca.cliente

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import cv.nhapesca.R
import cv.nhapesca.base.BaseActivity

/** C3 Fazer encomenda: escolhe-se o tipo de entrega e "Enviar pedido" abre o C7. */
class FazerEncomendaActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_fazer_encomenda)
        configurarCabecalhoVoltar("Fazer encomenda")

        // Lógica (equipa): quantidade, subtotal e total (campo_quantidade, txt_subtotal, txt_total).

        // Entrega no restaurante / levantar no cais (só destaque visual)
        val opcoes = listOf(
            findViewById<TextView>(R.id.opcao_entrega),
            findViewById<TextView>(R.id.opcao_cais),
        )
        opcoes.forEach { opcao -> opcao.setOnClickListener { selecionarChip(opcoes, opcao) } }

        findViewById<View>(R.id.btn_enviar_pedido).setOnClickListener {
            startActivity(Intent(this, PedidoEnviadoActivity::class.java))
        }
    }
}
