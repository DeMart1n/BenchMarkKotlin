//⠀⠀⠀⢘⣾⣾⣿⣾⣽⣯⣼⣿⣿⣴⣽⣿⣽⣭⣿⣿⣿⣿⣿⣧
//⠀⠀⠀⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿
//⠀⠀⠠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿
//⠀⠀⣰⣯⣾⣿⣿⡼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿
//⠀⠀⠛⠛⠋⠁⣠⡼⡙⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠁
//⠀⠀⠀⠤⣶⣾⣿⣿⣿⣦⡈⠉⠉⠉⠙⠻⣿⣿⣿⣿⣿⠿⠁⠀
//⠀⠀⠀⠀⠈⠟⠻⢛⣿⣿⣿⣷⣶⣦⣄⠀⠸⣿⣿⣿⠗⠀⠀⠀
//⠀⠀⠀⠀⠀⣼⠀⠄⣿⡿⠋⣉⠈⠙⢿⣿⣦⣿⠏⡠⠂⠀⠀⠀
//⠀⠀⠀⠀⢰⡌⠀⢠⠏⠇⢸⡇⠐⠀⡄⣿⣿⣃⠈⠀⠀⠀⠀⠀
//⠀⠀⠀⠀⠈⣻⣿⢫⢻⡆⡀⠁⠀⢈⣾⣿⠏⠀⠀⠀⠀⠀⠀⠀
//⠀⠀⠀⠀⢀⣿⣻⣷⣾⣿⣿⣷⢾⣽⢭⣍⠀⠀⠀⠀⠀⠀⠀⠀
//⠀⠀⠀⠀⣼⣿⣿⣿⣿⡿⠈⣹⣾⣿⡞⠐⠁⠀⠀⠀⠁⠀⠀⠀
//⠀⠀⠀⠨⣟⣿⢟⣯⣶⣿⣆⣘⣿⡟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀
//⠀⠀⠀⠀⠀⡆⠀⠐⠶⠮⡹⣸⡟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
import javax.swing.JFrame
import javax.swing.JTextArea
import javax.swing.SwingUtilities
import kotlin.system.measureTimeMillis

fun fibonacci(n: Int): Long {
    return if (n <= 1) 'n.toLong() else fibonacci(n - 1) + fibonacci(n - 2)
}

fun main() {
    SwingUtilities.invokeLater {
        val areaDeTexto = JTextArea()
        areaDeTexto.isEditable = false
        areaDeTexto.font = areaDeTexto.font.deriveFont(18f)
        areaDeTexto.text = "Iniciando o cálculo de Fibonacci para F(40)...\n\nAguarde, isso pode demorar alguns segundos."
        val janela = JFrame("Resultado do Fibonacci")
        janela.setSize(500, 300)
        janela.defaultCloseOperation = JFrame.EXIT_ON_CLOSE
        janela.setLocationRelativeTo(null)
        janela.add(areaDeTexto)
        janela.isVisible = true

        Thread {
            val numeroFIb = 40
            var resultado: Long = 0

            val tempoDeExecucao = measureTimeMillis {
                resultado = fibonacci(numeroFIb)
            }

            val textoFinal = """
                Cálculo Finalizado!
                Número: $numeroFIb
                ------------------------------------------
                O Resultado: $resultado
                ------------------------------------------
                Tempo de execução: $tempoDeExecucao ms
                ------------------------------------------
            """.trimIndent()
            SwingUtilities.invokeLater {
                areaDeTexto.text = textoFinal
            }
        }.start()
    }
}

