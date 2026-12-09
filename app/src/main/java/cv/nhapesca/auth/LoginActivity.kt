package cv.nhapesca.auth

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.Toast
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import cv.nhapesca.R
import cv.nhapesca.base.BaseActivity
import cv.nhapesca.cliente.MercadoActivity
import cv.nhapesca.pescador.InicioPescadorActivity
import cv.nhapesca.vendedor.LotesActivity

/** Login. */
class LoginActivity : BaseActivity() {

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        findViewById<View>(R.id.chip_cliente).setOnClickListener { entrar(MercadoActivity::class.java) }
        findViewById<View>(R.id.chip_pescador).setOnClickListener { entrar(InicioPescadorActivity::class.java) }
        findViewById<View>(R.id.chip_comerciante).setOnClickListener { entrar(LotesActivity::class.java) }
        // findViewById<View>(R.id.btn_entrar).setOnClickListener { entrar(MercadoActivity::class.java) }

        auth = FirebaseAuth.getInstance()

        findViewById<androidx.appcompat.widget.AppCompatButton>(R.id.btn_entrar).setOnClickListener {
            val email = findViewById<EditText>(R.id.campo_email).text.toString()
            val palavrapasse = findViewById<EditText>(R.id.campo_senha).text.toString()

            if (!email.isEmpty() && !palavrapasse.isEmpty()){
                auth.signInWithEmailAndPassword(email, palavrapasse)
                    .addOnCompleteListener(this) { task ->
                        if (task.isSuccessful){

                            val db = FirebaseFirestore.getInstance()

                            //nta pega userId atual de kel login
                            val userId = auth.currentUser?.uid


                            if(userId != null){
                                //nta bai na collection utilizadores nta filtra pa documento ku kel userId
                                db.collection("utilizadores").document(userId).get()
                                    .addOnSuccessListener { document ->
                                        if (document != null && document.exists()){
                                            //nta pega perfil
                                            val perfil = document.getString("perfil")

                                            when(perfil){
                                                "pescador" -> entrar(InicioPescadorActivity::class.java)

                                                 "comerciante" -> entrar(LotesActivity::class.java)

                                                "cliente" -> entrar(MercadoActivity::class.java)

                                                else -> Toast.makeText(this, "Erro!", Toast.LENGTH_LONG).show()
                                            }
                                        }
                                    }
                            }
                        } else{
                            Toast.makeText(this, "Email ou Senha incorreta", Toast.LENGTH_LONG).show()
                        }
                    }
            } else{
                Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_LONG).show()
            }
        }

        findViewById<View>(R.id.btn_criar_conta).setOnClickListener {
            startActivity(Intent(this, EscolherPerfilActivity::class.java))
        }

    }

    private fun entrar(destino: Class<*>) {
        startActivity(Intent(this, destino).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK))
    }
}
