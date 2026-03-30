package com.example.trabalhomobile3

class QuizSession {

    private val rodadas = FlagWarehouse.allFlags().shuffled().take(TOTAL_RODADAS)
    private var indiceAtual = 0
    private var totalPontos = 0

    fun currentRound(): NationFlag = rodadas[indiceAtual]

    fun currentPosition(): Int = indiceAtual + 1

    fun score(): Int = totalPontos

    fun evaluate(isCorrect: Boolean) {
        if (isCorrect) {
            totalPontos += PONTOS_POR_ACERTO
        }
    }

    fun isLastRound(): Boolean = indiceAtual == rodadas.lastIndex

    fun nextRound() {
        if (!isLastRound()) {
            indiceAtual++
        }
    }

    companion object {
        private const val TOTAL_RODADAS = 5
        private const val PONTOS_POR_ACERTO = 20
    }
}
