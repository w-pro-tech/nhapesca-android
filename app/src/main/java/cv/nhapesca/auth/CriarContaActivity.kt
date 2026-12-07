package cv.nhapesca.auth

import android.content.Intent
import android.os.Bundle
import android.view.View
import cv.nhapesca.R
import cv.nhapesca.base.BaseActivity
import cv.nhapesca.cliente.MercadoActivity
import cv.nhapesca.pescador.InicioPescadorActivity
import cv.nhapesca.vendedor.LotesActivity

/** Criar conta, passo 2: dados de acesso. O perfil vem do passo 1 (EscolherPerfilActivity). */
class CriarContaActivity : BaseActivity() {

    // private

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_criar_conta)

        findViewById<View>(R.id.btn_voltar).setOnClickListener { finish() }

        // Sem perfil (abertura direta), cai no Cliente.
        val destino = when (intent.getStringExtra(EscolherPerfilActivity.EXTRA_PERFIL)) {
            EscolherPerfilActivity.PESCADOR -> InicioPescadorActivity::class.java
            EscolherPerfilActivity.COMERCIANTE -> LotesActivity::class.java
            else -> MercadoActivity::class.java
        }
        findViewById<View>(R.id.btn_criar).setOnClickListener {
            startActivity(Intent(this, destino).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK))
        }
    }
}
