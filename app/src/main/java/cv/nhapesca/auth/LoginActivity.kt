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
 * Login. Só navegação: cada chip "Entrar como" abre o ecrã inicial desse perfil,
 * "Entrar" abre o do Cliente e "Criar conta" abre o registo.
 */
class LoginActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        findViewById<View>(R.id.chip_cliente).setOnClickListener { entrar(MercadoActivity::class.java) }
        findViewById<View>(R.id.chip_pescador).setOnClickListener { entrar(InicioPescadorActivity::class.java) }
        findViewById<View>(R.id.chip_comerciante).setOnClickListener { entrar(LotesActivity::class.java) }
        findViewById<View>(R.id.btn_entrar).setOnClickListener { entrar(MercadoActivity::class.java) }

        findViewById<View>(R.id.btn_criar_conta).setOnClickListener {
            startActivity(Intent(this, CriarContaActivity::class.java))
        }
    }

    /** Abre o ecrã inicial e limpa o histórico: "voltar" não regressa ao login. */
    private fun entrar(destino: Class<*>) {
        startActivity(Intent(this, destino).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK))
    }
}
