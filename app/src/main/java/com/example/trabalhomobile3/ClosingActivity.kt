package com.example.trabalhomobile3

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ClosingActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_closing)

        val nomeJogador = intent.getStringExtra(EXTRA_NOME_JOGADOR).orEmpty()
        val pontuacao = intent.getIntExtra(EXTRA_PONTUACAO_FINAL, 0)

        findViewById<TextView>(R.id.finalPlayerNameTextView).text =
            getString(R.string.rotulo_jogador_final, nomeJogador)
        findViewById<TextView>(R.id.finalScoreValueTextView).text =
            getString(R.string.rotulo_pontuacao_final, pontuacao)
    }

    fun restartFromBeginning(view: View) {
        val intent = Intent(this, WelcomeActivity::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
        startActivity(intent)
        finish()
    }

    companion object {
        const val EXTRA_NOME_JOGADOR = "finalPlayerName"
        const val EXTRA_PONTUACAO_FINAL = "finalScore"
    }
}
