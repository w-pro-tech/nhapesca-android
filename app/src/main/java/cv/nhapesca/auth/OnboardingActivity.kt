package cv.nhapesca.auth

import android.content.Intent
import android.os.Bundle
import android.view.View
import cv.nhapesca.R
import cv.nhapesca.base.BaseActivity

/** Onboarding.png: "Começar" leva ao Criar conta; "Já tenho conta" ao Login. */
class OnboardingActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboarding)

        findViewById<View>(R.id.btn_comecar).setOnClickListener {
            startActivity(Intent(this, CriarContaActivity::class.java))
        }
        findViewById<View>(R.id.btn_ja_tenho_conta).setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
        }
    }
}
