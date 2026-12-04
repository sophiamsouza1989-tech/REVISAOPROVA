import java.io.File

fun main() {
    val arquivo = File("numeros.txt")
    val pares = File("pares.txt")

    for (numero in 1..50) {
        arquivo.appendText("$numero\n")
    }

    val numeros = arquivo.readLines()

    pares.writeText("")

    for (numero in numeros) {
        val valor = numero.toInt()

        if (valor % 2 == 0) {
            pares.appendText("$valor\n")
        }
    }

    println("Números pares salvos com sucesso!")
}