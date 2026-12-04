package cv.nhapesca.auth

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import cv.nhapesca.R
import cv.nhapesca.base.BaseActivity
import cv.nhapesca.base.Perfil

/**
 * Criar conta.png: escolhe-se o perfil num dos três cartões e, em "Criar conta",
 * abre-se o ecrã inicial desse perfil (ainda sem validação nem API).
 */
class CriarContaActivity : BaseActivity() {

    private var escolhido: Perfil? = null

    /** Para cada perfil: o cartão, a caixa do ícone e a bolinha de seleção. */
    private class Opcao(val card: View, val icone: View, val radio: View)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_criar_conta)

        val opcoes = mapOf(
            Perfil.PESCADOR to Opcao(
                findViewById(R.id.card_pescador), findViewById(R.id.icone_pescador), findViewById(R.id.radio_pescador)),
            Perfil.COMERCIANTE to Opcao(
                findViewById(R.id.card_comerciante), findViewById(R.id.icone_comerciante), findViewById(R.id.radio_comerciante)),
            Perfil.CLIENTE to Opcao(
                findViewById(R.id.card_cliente), findViewById(R.id.icone_cliente), findViewById(R.id.radio_cliente)),
        )
        opcoes.forEach { (p, o) ->
            o.card.setOnClickListener { escolhido = p; marcar(opcoes) }
        }

        findViewById<View>(R.id.btn_voltar).setOnClickListener { finish() }

        findViewById<View>(R.id.btn_criar).setOnClickListener {
            val perfil = escolhido
            if (perfil == null) {
                Toast.makeText(this, "Selecione o seu perfil", Toast.LENGTH_SHORT).show()
            } else {
                startActivity(Intent(this, perfil.home).apply {
                    putExtra(Perfil.EXTRA, perfil.name)
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
                })
            }
        }
    }

    /** Destaca o cartão escolhido (contorno azul, ícone azul, bolinha azul). */
    private fun marcar(opcoes: Map<Perfil, Opcao>) {
        opcoes.forEach { (p, o) ->
            val ativo = p == escolhido
            o.card.setBackgroundResource(if (ativo) R.drawable.bg_perfil_card_ativo else R.drawable.bg_perfil_card)
            o.icone.setBackgroundResource(if (ativo) R.drawable.bg_perfil_icone_ativo else R.drawable.bg_perfil_icone)
            o.radio.setBackgroundResource(if (ativo) R.drawable.bg_radio_ativo else R.drawable.bg_radio)
        }
    }
}
