package cv.nhapesca

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore
import cv.nhapesca.auth.EscolherPerfilActivity
import cv.nhapesca.cliente.MercadoActivity
import cv.nhapesca.pescador.InicioPescadorActivity
import cv.nhapesca.vendedor.LotesActivity

class criar_conta_pescador : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var bd: FirebaseFirestore


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_criar_conta_pescador)

        auth = FirebaseAuth.getInstance()
        bd = Firebase.firestore

        findViewById<View>(R.id.btn_voltar).setOnClickListener { finish() }

        // Sem perfil (abertura direta), cai no Cliente.
        val destino = when (intent.getStringExtra(EscolherPerfilActivity.EXTRA_PERFIL)) {
            EscolherPerfilActivity.PESCADOR -> InicioPescadorActivity::class.java
            EscolherPerfilActivity.COMERCIANTE -> LotesActivity::class.java
            else -> MercadoActivity::class.java
        }
        findViewById<View>(R.id.btn_criar).setOnClickListener {

            val nomeUtilizador = findViewById<EditText>(R.id.campo_nome).text.toString()
            val email = findViewById<EditText>(R.id.campo_email).text.toString()
            val telefone = findViewById<EditText>(R.id.campo_telefone).text.toString()
            val palavrapasse = findViewById<EditText>(R.id.campo_senha).text.toString()
            val numeroLicensa = findViewById<EditText>(R.id.campo_numero_licenca).text.toString()
            val anosXP = findViewById<EditText>(R.id.campo_anos_experiencia).text.toString()

            if (!nomeUtilizador.isEmpty() && !email.isEmpty() && !telefone.isEmpty() && !palavrapasse.isEmpty()){

                auth.createUserWithEmailAndPassword(email, palavrapasse).addOnCompleteListener(this){ task ->
                    if (task.isSuccessful){

                        //nta pega userId
                        val userId = task.result?.user?.uid

                        val info_utilizador = hashMapOf(
                            "perfil" to "pescador",
                            "email" to email,
                            "nome" to nomeUtilizador,
                            "telefone" to telefone,
                            "numeroLicensa" to numeroLicensa,
                            "anosXP" to anosXP
                        )

                        //nta guardal na collection utilizadores ku userId como id de documento
                        if(userId != null){

                            bd.collection("utilizadores").document(userId).set(info_utilizador)
                                .addOnSuccessListener {
                                    Toast.makeText(this, "Registado!", Toast.LENGTH_LONG).show()
                                }
                                .addOnFailureListener {
                                    Toast.makeText(this, "Não foi possível registar", Toast.LENGTH_LONG).show()
                                }

                            startActivity(Intent(this, destino)
                                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or
                                        Intent.FLAG_ACTIVITY_CLEAR_TASK))
                        }


                        Toast.makeText(this, "Registado", Toast.LENGTH_LONG).show()

                        startActivity(Intent(this, destino)
                            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or
                                    Intent.FLAG_ACTIVITY_CLEAR_TASK))
                    } else{
                        Toast.makeText(this, "Não foi possível registar", Toast.LENGTH_LONG).show()
                    }
                }

           // startActivity(Intent(this, destino).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK))
        } else{
                Toast.makeText(application, "Preencha todos os campos!", Toast.LENGTH_LONG).show()
        }
    }
}
}