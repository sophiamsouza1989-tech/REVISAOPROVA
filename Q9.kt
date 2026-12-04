import java.io.File

fun main() {
    val arquivo = File("estoque_galpao.txt")

    arquivo.writeText(
        "10,5,-1,8\n" +
                "7,12,4,9\n" +
                "6,-1,0,15"
    )

    val linhas = arquivo.readLines()

    val matriz = Array(3) {
        IntArray(4)
    }

    for (i in 0 until 3) {
        val valores = linhas[i].split(",")

        for (j in 0 until 4) {
            matriz[i][j] = valores[j].toInt()
        }
    }

    var alertaEncontrado = false

    for (i in matriz.indices) {
        for (j in matriz[i].indices) {

            val quantidade = matriz[i][j]

            if (quantidade == -1) {
                continue
            }

            if (quantidade == 0) {
                println(
                    "ALERTA CRÍTICO: Ruptura de estoque na linha ${i + 1}, coluna ${j + 1}!"
                )

                alertaEncontrado = true
                break
            }
        }

        if (alertaEncontrado) {
            break
        }
    }

    if (!alertaEncontrado) {
        println("Nenhuma ruptura de estoque encontrada!")
    }
}