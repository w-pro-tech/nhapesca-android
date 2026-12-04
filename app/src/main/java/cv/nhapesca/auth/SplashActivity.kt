package cv.nhapesca.auth

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import cv.nhapesca.R
import cv.nhapesca.base.BaseActivity

/** inicio.png: ecrã de arranque. "Entrar" leva ao Onboarding. */
class SplashActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        findViewById<Button>(R.id.btn_entrar).setOnClickListener {
            startActivity(Intent(this, OnboardingActivity::class.java))
            finish() // o "voltar" no Onboarding sai da app em vez de regressar ao splash
        }
    }
}
