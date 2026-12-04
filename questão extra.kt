import java.io.File

fun main() {

    val arquivo = File("consumo_energia.txt")

    if (!arquivo.exists()) {
        println("ERRO: Arquivo não encontrado!")
        return
    }

    val linhas = arquivo.readLines()

    val matriz = Array(4) {
        DoubleArray(5)
    }

    for (i in 0 until 4) {
        val valores = linhas[i].split(",")

        for (j in 0 until 5) {
            matriz[i][j] = valores[j].toDouble()
        }
    }

    val consumoLinhas = DoubleArray(4)
    var consumoTotal = 0.0
    var falhaEncontrada = false

    for (i in matriz.indices) {

        var consumoIndividual = 0.0

        for (j in matriz[i].indices) {

            val consumo = matriz[i][j]

            if (consumo < 0.0) {
                println("FALHA CRÍTICA: Erro de leitura na Linha ${i + 1}, Turno ${j + 1}!")

                falhaEncontrada = true
                break
            }

            if (consumo == 0.0) {
                continue
            }

            consumoIndividual += consumo
        }

        if (falhaEncontrada) {
            break
        }

        consumoLinhas[i] = consumoIndividual
        consumoTotal += consumoIndividual
    }
    
    if (!falhaEncontrada) {

        val relatorio = File("relatorio_consumo.txt")

        relatorio.writeText("=== RELATÓRIO DE CONSUMO ENERGÉTICO ===\n\n")

        for (i in consumoLinhas.indices) {
            relatorio.appendText(
                "Linha ${i + 1}: ${consumoLinhas[i]} kWh\n"
            )
        }

        relatorio.appendText("\nConsumo total da fábrica: $consumoTotal kWh\n")

        println("Análise concluída com sucesso!")
        println("Relatório gerado em: ${relatorio.absolutePath}")

    } else {
        println("Análise interrompida. Relatório não foi gerado.")
    }
}