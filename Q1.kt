import java.io.File

fun main() {
    val arquivo = File("diario.txt")

    println("Como foi seu dia?")
    val frase = readln()

    arquivo.writeText(frase)

    println("\nConteúdo salvo no diário:")
    println(arquivo.readText())
}