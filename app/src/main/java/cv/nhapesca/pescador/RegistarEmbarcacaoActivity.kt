package cv.nhapesca.pescador

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.Toast
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore
import cv.nhapesca.R
import cv.nhapesca.base.BaseActivity
import kotlin.jvm.java

/** P3 Registar embarcação. */
class RegistarEmbarcacaoActivity : BaseActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var bd: FirebaseFirestore


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registar_embarcacao)

        auth = FirebaseAuth.getInstance()
        bd = Firebase.firestore


        configurarCabecalhoVoltar("Registar Embarcação")

        findViewById<View>(R.id.btn_guardar).setOnClickListener {

            val nomeBarco = findViewById<EditText>(R.id.campo_nome).text.toString()
            val matriculaBarco = findViewById<EditText>(R.id.campo_matricula).text.toString()
            val capacidadeMaxima = findViewById<EditText>(R.id.campo_capacidade).text.toString()
            val comprimentoBarco = findViewById<EditText>(R.id.campo_comprimento).text.toString()


            if (!nomeBarco.isEmpty() && !matriculaBarco.isEmpty() && !capacidadeMaxima.isEmpty() && !comprimentoBarco.isEmpty()){

                val info_barco = hashMapOf(
                    "nome_barco" to nomeBarco,
                    "matricula_barco" to matriculaBarco,
                    "capacidade_maxima" to capacidadeMaxima,
                    "comprimento_barco" to comprimentoBarco
                )

               // val user = bd.collection("utilizadores").document(userId).collection("embarcacoes")
                val userId = auth.currentUser?.uid

                val bd = FirebaseFirestore.getInstance()

                if (userId != null) {

                    bd.collection("utilizadores").document(userId).collection("embarcacoes").add(info_barco)

                        .addOnSuccessListener {
                            Toast.makeText(this, "Barco registado com sucesso!", Toast.LENGTH_LONG).show()
                            val intent = Intent(this, InicioPescadorActivity::class.java)
                            startActivity(intent)

                        }
                        .addOnFailureListener {
                            Toast.makeText(this, "Barco não registado!", Toast.LENGTH_LONG).show()
                        }


                }



            }

                //finish()
        }
    }
}
