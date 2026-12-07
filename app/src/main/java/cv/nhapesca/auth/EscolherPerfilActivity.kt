package cv.nhapesca.auth

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import cv.nhapesca.R
import cv.nhapesca.base.BaseActivity
import cv.nhapesca.criar_conta_comerciante
import cv.nhapesca.criar_conta_pescador

/** Criar conta, passo 1: escolher o perfil e avançar para o formulário. */


/**
 * linssin nu tem k gera um espécie de time exato k conta foi criado (opcional)
 *
 *
 * na comereciante nu ta pui campos: nome empresa, nif, localizacao
 *
 * na pescador: numeroLicensa, anosExperiencia
 *
 *
 *
 *
 *
 */
class EscolherPerfilActivity : BaseActivity() {

    private class Opcao(val perfil: String, val card: Int, val icone: Int, val radio: Int)

    private val opcoes = listOf(
        Opcao(PESCADOR, R.id.card_pescador, R.id.icone_pescador, R.id.radio_pescador),
        Opcao(COMERCIANTE, R.id.card_comerciante, R.id.icone_comerciante, R.id.radio_comerciante),
        Opcao(CLIENTE, R.id.card_cliente, R.id.icone_cliente, R.id.radio_cliente),
    )

    private var escolhido: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        setContentView(R.layout.activity_escolher_perfil)

        findViewById<View>(R.id.btn_voltar).setOnClickListener { finish() }
        opcoes.forEach { opcao -> findViewById<View>(opcao.card).setOnClickListener { escolher(opcao.perfil) } }

        findViewById<View>(R.id.btn_avancar).setOnClickListener {
            //linssin dependendo de perfil q scodje

            if (escolhido == CLIENTE) {
                startActivity(Intent(this, CriarContaActivity::class.java).putExtra(EXTRA_PERFIL, escolhido))
            } else if(escolhido ==  PESCADOR) {
                startActivity(Intent(this, criar_conta_pescador::class.java).putExtra(EXTRA_PERFIL, escolhido))
            } else if(escolhido == COMERCIANTE) {
                startActivity(Intent(this, criar_conta_comerciante::class.java).putExtra(EXTRA_PERFIL, escolhido))
            } else {
                Toast.makeText(this, "Esoclha um tipo de perfil.", Toast.LENGTH_SHORT).show()
            }
            //startActivity(Intent(this, CriarContaActivity::class.java).putExtra(EXTRA_PERFIL, escolhido))
        }
    }

    /** Marca o cartão escolhido (contorno azul, bolinha cheia) e ativa o botão Avançar. */
    private fun escolher(perfil: String) {
        escolhido = perfil
        opcoes.forEach { opcao ->
            val ativo = opcao.perfil == perfil
            findViewById<View>(opcao.card).setBackgroundResource(if (ativo) R.drawable.bg_perfil_card_ativo else R.drawable.bg_perfil_card)
            findViewById<View>(opcao.icone).setBackgroundResource(if (ativo) R.drawable.bg_perfil_icone_ativo else R.drawable.bg_perfil_icone)
            findViewById<View>(opcao.radio).setBackgroundResource(if (ativo) R.drawable.bg_radio_ativo else R.drawable.bg_radio)
        }
        findViewById<View>(R.id.btn_avancar).apply { isEnabled = true; alpha = 1f }
    }



    companion object {
        const val EXTRA_PERFIL = "perfil"
        const val PESCADOR = "pescador"
        const val COMERCIANTE = "comerciante"
        const val CLIENTE = "cliente"
    }



}
