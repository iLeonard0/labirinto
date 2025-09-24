package org.example.classes

class Jogador(var x: Int, var y: Int) {
    fun mover(dx: Int, dy: Int, mapa: Mapa): Boolean {
        val novoX = x + dx
        val novoY = y + dy

        if (mapa.isPosicaoValida(novoX, novoY)) {
            x = novoX
            y = novoY
            return true
        }

        return false
    }
}