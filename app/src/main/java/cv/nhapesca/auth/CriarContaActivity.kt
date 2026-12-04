package cv.nhapesca.auth

import android.content.Intent
import android.os.Bundle
import android.view.View
import cv.nhapesca.R
import cv.nhapesca.base.BaseActivity
import cv.nhapesca.cliente.MercadoActivity
import cv.nhapesca.pescador.InicioPescadorActivity
import cv.nhapesca.vendedor.LotesActivity

/**
 * Criar conta. Só navegação: tocar num cartão de perfil abre o ecrã inicial desse perfil,
 * "Criar conta" abre o do Cliente e a seta volta ao ecrã anterior.
 */
class CriarContaActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_criar_conta)

        findViewById<View>(R.id.btn_voltar).setOnClickListener { finish() }

        findViewById<View>(R.id.card_pescador).setOnClickListener { entrar(InicioPescadorActivity::class.java) }
        findViewById<View>(R.id.card_comerciante).setOnClickListener { entrar(LotesActivity::class.java) }
        findViewById<View>(R.id.card_cliente).setOnClickListener { entrar(MercadoActivity::class.java) }
        findViewById<View>(R.id.btn_criar).setOnClickListener { entrar(MercadoActivity::class.java) }
    }

    /** Abre o ecrã inicial e limpa o histórico: "voltar" não regressa ao registo. */
    private fun entrar(destino: Class<*>) {
        startActivity(Intent(this, destino).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK))
    }
}
