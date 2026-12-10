package cv.nhapesca.pescador

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore
import cv.nhapesca.R

/** P2 Embarcações. */
class EmbarcacoesActivity : PescadorBaseActivity() {

    private lateinit var bd: FirebaseFirestore
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_embarcacoes)
        configurarCabecalho("Embarcações", "NhaPesca", "FROTA")
        configurarBarraPescador(BARCOS)

        bd = Firebase.firestore

        val userId = auth.currentUser?.uid

        if(userId != null){
            bd.collection("utilizadores").document(userId).collection("embarcacoes")
                .get().addOnSuccessListener { result ->
                    for (document in result){
                        val nomeBarco = document.getString("nome_barco") ?: ""
                        val comprimento = document.getString("comprimento_barco") ?: ""
                        val lotacao = document.getString("capacidade_maxima") ?: ""

                        findViewById<TextView>(R.id.nomeBarco).setText(nomeBarco)
                        findViewById<TextView>(R.id.comprimentobarco).setText(comprimento)
                        findViewById<TextView>(R.id.capMax).setText(lotacao)
                    }
                }
        }

        listOf(R.id.card_1 to 0, R.id.btn_detalhes_1 to 0, R.id.card_2 to 1, R.id.btn_detalhes_2 to 1)
            .forEach { (id, indice) ->
                findViewById<View>(id).setOnClickListener { DetalhesEmbarcacaoActivity.abrir(this, indice) }
            }

        findViewById<View>(R.id.btn_registar_embarcacao).setOnClickListener {
            startActivity(Intent(this, RegistarEmbarcacaoActivity::class.java))
        }
    }
}
