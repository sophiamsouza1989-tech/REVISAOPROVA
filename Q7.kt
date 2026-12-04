import java.io.File

fun main() {
    val turmaA = File("turma_a.txt")
    val turmaB = File("turma_b.txt")
    val listaGeral = File("lista_geral.txt")

    turmaA.writeText(
        "Ana\nCarlos\nBeatriz\nDaniel"
    )

    turmaB.writeText(
        "Fernanda\nEduardo\nGabriel\nMariana"
    )

    val alunos = turmaA.readLines() + turmaB.readLines()

    val ordenados = alunos.sorted()

    listaGeral.writeText(ordenados.joinToString("\n"))

    println("Lista geral criada com sucesso!")

    println(listaGeral.readText())
}