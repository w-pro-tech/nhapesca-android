package cv.nhapesca.auth

import android.content.Intent
import android.os.Bundle
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.view.View
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import cv.nhapesca.R
import cv.nhapesca.base.BaseActivity
import cv.nhapesca.base.Perfil

/**
 * Login.png. Sem backend, o perfil com que se entra é escolhido nos três chips
 * "Entrar como (demonstração)"; depois, "Entrar" abre o ecrã inicial desse perfil.
 */
class LoginActivity : BaseActivity() {

    private var perfil = Perfil.CLIENTE
    private var senhaVisivel = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val chips = mapOf(
            Perfil.CLIENTE to findViewById<TextView>(R.id.chip_cliente),
            Perfil.PESCADOR to findViewById<TextView>(R.id.chip_pescador),
            Perfil.COMERCIANTE to findViewById<TextView>(R.id.chip_comerciante),
        )
        chips.forEach { (p, chip) ->
            chip.setOnClickListener { perfil = p; marcarChips(chips) }
        }
        marcarChips(chips)

        val campoSenha = findViewById<EditText>(R.id.campo_senha)
        findViewById<View>(R.id.btn_ver_senha).setOnClickListener {
            senhaVisivel = !senhaVisivel
            campoSenha.transformationMethod =
                if (senhaVisivel) HideReturnsTransformationMethod.getInstance()
                else PasswordTransformationMethod.getInstance()
            campoSenha.setSelection(campoSenha.text.length)
        }

        findViewById<View>(R.id.btn_esqueceu).setOnClickListener {
            Toast.makeText(this, "Recuperação de palavra-passe: em breve", Toast.LENGTH_SHORT).show()
        }

        // TODO (equipa): autenticar com Firebase e obter o perfil da conta, em vez dos chips de demonstração.
        findViewById<View>(R.id.btn_entrar).setOnClickListener {
            startActivity(Intent(this, perfil.home).apply {
                putExtra(Perfil.EXTRA, perfil.name)
                // Limpa o histórico: "voltar" no ecrã inicial não regressa ao login.
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
            })
        }

        findViewById<View>(R.id.btn_criar_conta).setOnClickListener {
            startActivity(Intent(this, CriarContaActivity::class.java))
        }
    }

    /** Pinta o chip do perfil escolhido de azul escuro e os outros de branco. */
    private fun marcarChips(chips: Map<Perfil, TextView>) {
        chips.forEach { (p, chip) ->
            val ativo = p == perfil
            chip.setBackgroundResource(if (ativo) R.drawable.bg_chip_ativo else R.drawable.bg_chip)
            chip.setTextColor(ContextCompat.getColor(this, if (ativo) R.color.white else R.color.texto))
        }
    }
}
