package cv.nhapesca.auth

import android.content.Intent
import android.os.Bundle
import android.view.View
import cv.nhapesca.R
import cv.nhapesca.base.BaseActivity

/** Onboarding. */
class OnboardingActivity : BaseActivity() {

    // privvate

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboarding)

        findViewById<View>(R.id.btn_comecar).setOnClickListener {

            //linsin prumero eh ten k bai pa menu de escodje kal perfil q cre!!
           // startActivity(Intent(this, CriarContaActivity::class.java))
            startActivity(Intent(this, EscolherPerfilActivity::class.java))
        }
        findViewById<View>(R.id.btn_ja_tenho_conta).setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
        }
    }
}
