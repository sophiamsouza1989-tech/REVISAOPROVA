import java.io.File

fun main() {
    val nomes = arrayOf("Ana", "Carlos", "Maria", "João")

    val notas = Array(4) {
        DoubleArray(3)
    }

    notas[0] = doubleArrayOf(8.0, 7.0, 9.0)
    notas[1] = doubleArrayOf(5.0, 6.0, 4.0)
    notas[2] = doubleArrayOf(9.0, 8.0, 10.0)
    notas[3] = doubleArrayOf(6.0, 5.0, 7.0)

    val arquivo = File("boletim_final.txt")

    arquivo.writeText("=== BOLETIM ESCOLAR ===\n")

    for (i in notas.indices) {
        var soma = 0.0

        for (j in notas[i].indices) {
            soma += notas[i][j]
        }

        val media = soma / 3

        val situacao = if (media >= 7.0) {
            "Aprovado"
        } else {
            "Reprovado"
        }

        arquivo.appendText(
            "Aluno: ${nomes[i]} | Média: $media | Situação: $situacao\n"
        )
    }

    println("Boletim gerado com sucesso!")
}