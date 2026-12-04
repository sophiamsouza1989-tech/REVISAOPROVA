import java.io.File

fun main() {
    val arquivo = File("sistema.log")

    val eventos = arrayOf(
        "Sistema iniciado",
        "Usuário logado",
        "Backup concluído",
        "Sistema encerrado"
    )

    for (evento in eventos) {
        arquivo.appendText("$evento\n")
    }

    println("Eventos registrados com sucesso!")
}