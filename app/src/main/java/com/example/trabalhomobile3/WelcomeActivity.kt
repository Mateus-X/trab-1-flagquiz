package com.example.trabalhomobile3

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class WelcomeActivity : AppCompatActivity() {

    private lateinit var inputNome: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)
        inputNome = findViewById(R.id.playerInputEditText)
    }

    fun launchGame(view: View) {
        val nomeJogador = inputNome.text.toString().trim()

        if (nomeJogador.isEmpty()) {
            Toast.makeText(this, R.string.mensagem_nome_obrigatorio, Toast.LENGTH_SHORT).show()
            return
        }

        startActivity(
            Intent(this, RoundActivity::class.java).putExtra(RoundActivity.EXTRA_PLAYER, nomeJogador)
        )
    }
}
