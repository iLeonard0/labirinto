package org.example.geradorDeMapa

object GeradorDeMapa {
    fun gerar(largura: Int, altura: Int): Array<CharArray> {
        val mapa = Array(altura) { CharArray(largura) { '#' } }
        val visitados = Array(altura) { BooleanArray(largura) }

        fun esculpir(x: Int, y: Int) {
            visitados[y][x] = true
            mapa[y][x] = ' '

            val direcoes = mutableListOf(Pair(0, -2), Pair(0, 2), Pair(-2, 0), Pair(2, 0))
            direcoes.shuffle()

            for ((dx, dy) in direcoes) {
                val nx = x + dx
                val ny = y + dy

                if (nx in 1 until largura - 1 && ny in 1 until altura - 1 && !visitados[ny][nx]) {
                    mapa[y + dy / 2][x + dx / 2] = ' '
                    esculpir(nx, ny)
                }
            }
        }

        esculpir(1, 1)

        mapa[1][0] = 'E'
        mapa[altura - 2][largura - 1] = 'S'

        return mapa
    }
}