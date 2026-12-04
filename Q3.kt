import java.io.File

fun main() {
    val arquivo = File("poema.txt")

    arquivo.writeText(
        "O sol nasceu\n" +
                "O dia começou\n" +
                "Os pássaros cantam\n" +
                "O vento soprou\n" +
                "E a noite chegou"
    )

    if (arquivo.exists()) {
        val linhas = arquivo.readLines()
        val conteudo = arquivo.readText()

        println("Quantidade de linhas: ${linhas.size}")
        println("Quantidade de caracteres: ${conteudo.length}")
    } else {
        println("Arquivo não encontrado!")
    }
}