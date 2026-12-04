import java.io.File

fun main() {
    val arquivo = File("senhas.txt")
    val aprovadas = File("senhas_aprovadas.txt")

    arquivo.writeText(
        "123\n" +
                "abc123\n" +
                "senha123\n" +
                "12345\n" +
                "kotlin2026\n" +
                "oi"
    )

    aprovadas.writeText("")

    arquivo.forEachLine { senha ->

        if (senha.length < 6) {
            return@forEachLine
        }

        aprovadas.appendText("$senha\n")
    }

    println("Senhas válidas salvas com sucesso!")
}