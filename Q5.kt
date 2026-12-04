import java.io.File

fun main() {
    val arquivo = File("funcionarios.txt")

    arquivo.writeText(
        "Ana;3500.0\n" +
                "Carlos;2500.0\n" +
                "Maria;4000.0\n" +
                "João;2000.0"
    )

    val linhas = arquivo.readLines()

    var soma = 0.0

    for (linha in linhas) {
        val dados = linha.split(";")
        val salario = dados[1].toDouble()

        soma += salario
    }

    val media = soma / linhas.size

    println("Média salarial: R$ $media")
    println("\nFuncionários acima da média:")

    for (linha in linhas) {
        val dados = linha.split(";")
        val nome = dados[0]
        val salario = dados[1].toDouble()

        if (salario > media) {
            println(nome)
        }
    }
}