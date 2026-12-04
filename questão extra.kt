import java.io.File

fun main() {

    val arquivo = File("consumo_energia.txt")

    // 1. Verificar se o arquivo existe
    if (!arquivo.exists()) {
        println("ERRO: Arquivo não encontrado!")
        return
    }

    // 2. Ler o arquivo
    val linhas = arquivo.readLines()

    // 3. Criar e preencher a matriz
    val matriz = Array(4) {
        DoubleArray(5)
    }

    for (i in 0 until 4) {
        val valores = linhas[i].split(",")

        for (j in 0 until 5) {
            matriz[i][j] = valores[j].toDouble()
        }
    }

    // 4. Criar variáveis para armazenar os consumos
    val consumoLinhas = DoubleArray(4)
    var consumoTotal = 0.0
    var falhaEncontrada = false

    // 5. Percorrer a matriz
    for (i in matriz.indices) {

        var consumoIndividual = 0.0

        for (j in matriz[i].indices) {

            val consumo = matriz[i][j]

            // Verificar falha no sensor
            if (consumo < 0.0) {
                println("FALHA CRÍTICA: Erro de leitura na Linha ${i + 1}, Turno ${j + 1}!")

                falhaEncontrada = true
                break
            }

            // Ignorar turnos em manutenção
            if (consumo == 0.0) {
                continue
            }

            // Somar consumo da linha
            consumoIndividual += consumo
        }

        // Interromper também o laço externo
        if (falhaEncontrada) {
            break
        }

        consumoLinhas[i] = consumoIndividual
        consumoTotal += consumoIndividual
    }

    // 6. Gerar relatório somente se não houver falhas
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