package cv.nhapesca.cliente

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import cv.nhapesca.R
import cv.nhapesca.auth.LoginActivity

/** C10 O meu perfil (separador Perfil). "Terminar sessão" volta ao Login e limpa o histórico. */
class PerfilClienteActivity : ClienteBaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_perfil_cliente)
        configurarCabecalho("Perfil", "NhaPesca - Mar de Cabo Verde")
        configurarBarraCliente(PERFIL)

        findViewById<View>(R.id.btn_editar).setOnClickListener {
            Toast.makeText(this, "Edição de perfil: em breve", Toast.LENGTH_SHORT).show()
        }
        findViewById<View>(R.id.btn_sair).setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
            })
        }
    }
}
