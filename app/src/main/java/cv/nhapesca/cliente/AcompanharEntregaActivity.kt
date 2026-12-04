package cv.nhapesca.cliente

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Toast
import cv.nhapesca.R
import cv.nhapesca.base.BaseActivity

/**
 * C5 Acompanhar entrega. "Ligar" e "WhatsApp" usam Intents implícitos (marcador e browser);
 * "Confirmar receção" abre o C8.
 */
class AcompanharEntregaActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_acompanhar_entrega)
        configurarCabecalhoVoltar("Acompanhar")

        findViewById<View>(R.id.btn_ligar).setOnClickListener {
            iniciar(Intent(Intent.ACTION_DIAL, Uri.parse("tel:+2389924810")))
        }
        findViewById<View>(R.id.btn_whatsapp).setOnClickListener {
            iniciar(Intent(Intent.ACTION_VIEW, Uri.parse("https://wa.me/2389924810")))
        }
        findViewById<View>(R.id.btn_confirmar_rececao).setOnClickListener {
            startActivity(Intent(this, EntregaRecebidaActivity::class.java))
        }
    }

    /** Abre a app externa; se não houver nenhuma que sirva, avisa em vez de falhar. */
    private fun iniciar(intent: Intent) {
        try {
            startActivity(intent)
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(this, "Nenhuma app disponível para esta ação", Toast.LENGTH_SHORT).show()
        }
    }
}
