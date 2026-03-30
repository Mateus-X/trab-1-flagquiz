package com.example.trabalhomobile3

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RoundActivity : AppCompatActivity() {

    private lateinit var textoProgresso: TextView
    private lateinit var campoPais: EditText
    private lateinit var imagemAtual: ImageView
    private lateinit var textoRetorno: TextView
    private lateinit var botaoContinuar: Button

    private val sessao = QuizSession()
    private var aguardandoTroca = false
    private var nomeJogador = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_round)

        nomeJogador = intent.getStringExtra(EXTRA_PLAYER).orEmpty()
        textoProgresso = findViewById(R.id.stageCounterTextView)
        campoPais = findViewById(R.id.guessCountryEditText)
        imagemAtual = findViewById(R.id.flagStageImageView)
        textoRetorno = findViewById(R.id.answerStatusTextView)
        botaoContinuar = findViewById(R.id.primaryActionButton)

        paintRound()
    }

    fun proceedRound(view: View) {
        if (aguardandoTroca) {
            moveAhead()
        } else {
            checkCurrentAnswer()
        }
    }

    private fun checkCurrentAnswer() {
        val tentativa = campoPais.text.toString()
        if (tentativa.isBlank()) {
            Toast.makeText(this, R.string.mensagem_resposta_obrigatoria, Toast.LENGTH_SHORT).show()
            return
        }

        val respostaCorreta = sessao.currentRound().nomeExibicao
        val acertou = TextCleaner.normalize(tentativa) == TextCleaner.normalize(respostaCorreta)
        sessao.evaluate(acertou)
        showAnswerFeedback(acertou, respostaCorreta)

        aguardandoTroca = true
        campoPais.isEnabled = false
        botaoContinuar.text = if (sessao.isLastRound()) {
            getString(R.string.texto_encerrar)
        } else {
            getString(R.string.texto_avancar)
        }
    }

    private fun moveAhead() {
        if (sessao.isLastRound()) {
            val intent = Intent(this, ClosingActivity::class.java)
            intent.putExtra(ClosingActivity.EXTRA_NOME_JOGADOR, nomeJogador)
            intent.putExtra(ClosingActivity.EXTRA_PONTUACAO_FINAL, sessao.score())
            startActivity(intent)
            finish()
            return
        }

        sessao.nextRound()
        paintRound()
    }

    private fun paintRound() {
        val rodada = sessao.currentRound()
        textoProgresso.text = getString(R.string.texto_rodada, sessao.currentPosition(), 5)
        imagemAtual.setImageResource(rodada.idDrawable)
        campoPais.setText("")
        campoPais.isEnabled = true
        textoRetorno.text = ""
        textoRetorno.visibility = View.INVISIBLE
        botaoContinuar.text = getString(R.string.texto_confirmar)
        aguardandoTroca = false
    }

    private fun showAnswerFeedback(acertou: Boolean, respostaCorreta: String) {
        textoRetorno.visibility = View.VISIBLE
        if (acertou) {
            textoRetorno.text = getString(R.string.mensagem_acerto)
            textoRetorno.setTextColor(Color.parseColor("#1B5E20"))
        } else {
            textoRetorno.text = getString(R.string.mensagem_erro, respostaCorreta)
            textoRetorno.setTextColor(Color.parseColor("#B71C1C"))
        }
    }

    companion object {
        const val EXTRA_PLAYER = "playerName"
    }
}
