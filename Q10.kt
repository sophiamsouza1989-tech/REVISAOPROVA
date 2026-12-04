import java.io.File

fun main() {
    val arquivo = File("ranking.txt")

    arquivo.writeText(
        "Ana;1500\n" +
                "Carlos;1200\n" +
                "Maria;1800\n" +
                "João;900\n" +
                "Pedro;1400"
    )

    val jogadores = mutableListOf<Pair<String, Int>>()

    arquivo.forEachLine { linha ->
        val dados = linha.split(";")

        val nome = dados[0]
        val pontos = dados[1].toInt()

        jogadores.add(Pair(nome, pontos))
    }

    println("Digite o nome do novo jogador:")
    val novoNome = readln()

    println("Digite a pontuação:")
    val novosPontos = readln().toInt()

    jogadores.add(Pair(novoNome, novosPontos))

    val ranking = jogadores.sortedByDescending {
        it.second
    }.take(5)

    arquivo.writeText("")

    for (jogador in ranking) {
        arquivo.appendText("${jogador.first};${jogador.second}\n")
    }

    println("\n=== RANKING ATUALIZADO ===")

    for ((indice, jogador) in ranking.withIndex()) {
        println("${indice + 1}º - ${jogador.first}: ${jogador.second} pontos")
    }
}