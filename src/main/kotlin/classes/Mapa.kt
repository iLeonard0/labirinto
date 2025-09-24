package org.example.classes

import org.example.geradorDeMapa.GeradorDeMapa

class Mapa(val largura: Int, val altura: Int) {
    val grid: Array<CharArray> = GeradorDeMapa.gerar(largura, altura)

    fun exibir() {
        for (linha in grid) {
            println(linha.joinToString(" "))
        }
    }

    fun isPosicaoValida(x: Int, y: Int): Boolean {
        return x in 0 until largura && y in 0 until altura && grid[y][x] != '#'
    }

    fun isSaida(x: Int, y: Int): Boolean {
        return grid[y][x] == 'S'
    }
}