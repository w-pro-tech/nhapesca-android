package cv.nhapesca.vendedor

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import cv.nhapesca.R
import cv.nhapesca.auth.LoginActivity

/** V12 O meu perfil (separador Perfil). "Terminar sessão" volta ao Login e limpa o histórico. */
class PerfilVendedorActivity : VendedorBaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_perfil_vendedor)
        configurarCabecalho("Perfil", "NhaPesca - Mar de Cabo Verde")
        configurarBarraVendedor(PERFIL)

        findViewById<View>(R.id.btn_editar).setOnClickListener { emBreve("Edição de perfil") }
        findViewById<View>(R.id.opcao_senha).setOnClickListener { emBreve("Alterar palavra-passe") }
        findViewById<View>(R.id.opcao_notificacoes).setOnClickListener { emBreve("Notificações") }

        findViewById<View>(R.id.btn_sair).setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
            })
        }
    }

    private fun emBreve(nome: String) {
        Toast.makeText(this, "$nome: em breve", Toast.LENGTH_SHORT).show()
    }
}
