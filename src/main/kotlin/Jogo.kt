package org.example

import org.example.classes.Jogador
import org.example.classes.Mapa
import kotlin.system.exitProcess
import kotlin.time.Duration
import kotlin.time.ExperimentalTime
import kotlin.time.measureTime

@OptIn(ExperimentalTime::class)
class Jogo {

    private var nivelAtual = 1
    private val maxNiveis = 3
    private var tempoTotal: Duration = Duration.ZERO

    fun iniciar() {
        val tempoDeJogo = measureTime {
            while (nivelAtual <= maxNiveis) {
                jogarNivel()
                nivelAtual++
            }
        }
        tempoTotal = tempoDeJogo
        vitoria()
    }

    private fun jogarNivel() {
        val largura = 11 + (nivelAtual - 1) * 4
        val altura = 7 + (nivelAtual - 1) * 2
        val mapa = Mapa(largura, altura)
        val jogador = Jogador(0, 1)

        var mensagemDeStatus = ""

        while (true) {
            limparTela()
            println("Nível: $nivelAtual")
            println("Use 'w', 'a', 's', 'd' para mover. Use 'q' para sair.")
            exibirMapaComJogador(mapa, jogador)

            if (mensagemDeStatus.isNotBlank()) {
                println("\n$mensagemDeStatus")
            }

            if (mapa.isSaida(jogador.x, jogador.y)) {
                println("\nVocê encontrou a saída! Indo para o próximo nível...")
                Thread.sleep(2000)
                break
            }

            print("Mover: ")
            val direcao = readlnOrNull()?.lowercase()

            mensagemDeStatus = ""

            when (direcao) {
                "w" -> if (!jogador.mover(0, -1, mapa)) mensagemDeStatus = "Você bateu na parede!"
                "a" -> if (!jogador.mover(-1, 0, mapa)) mensagemDeStatus = "Você bateu na parede!"
                "s" -> if (!jogador.mover(0, 1, mapa)) mensagemDeStatus = "Você bateu na parede!"
                "d" -> if (!jogador.mover(1, 0, mapa)) mensagemDeStatus = "Você bateu na parede!"
                "q" -> {
                    println("Saindo do jogo...")
                    exitProcess(0)
                }
                else -> {
                    mensagemDeStatus = "Comando inválido. Use w, a, s, d."
                }
            }
        }
    }

    private fun exibirMapaComJogador(mapa: Mapa, jogador: Jogador) {
        val gridComJogador = mapa.grid.map { it.clone() }.toTypedArray()
        gridComJogador[jogador.y][jogador.x] = 'P'
        for (linha in gridComJogador) {
            println(linha.joinToString(" "))
        }
    }

    private fun limparTela() {
        print("\u001b[H\u001b[2J")
        System.out.flush()
    }

    private fun vitoria() {
        limparTela()
        println("=============================================")
        println("   PARABÉNS! VOCÊ VENCEU TODOS OS NÍVEIS!    ")
        println("=============================================")
        println("Tempo total de jogo: ${tempoTotal.inWholeSeconds} segundos")
        println()
    }
}