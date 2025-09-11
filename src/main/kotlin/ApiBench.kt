import com.github.kittinunf.fuel.Fuel
import com.github.kittinunf.result.Result
import io.github.cdimascio.dotenv.dotenv
import javax.swing.JFrame
import javax.swing.JScrollPane
import javax.swing.JTextArea
import javax.swing.SwingUtilities
import kotlin.system.measureTimeMillis

// Carregamos as configurações do .env apenas uma vez
val dotenv = dotenv()
fun verifica_api_key(): String? {
    val apiKey = dotenv["API_KEY"]
    if (apiKey.isNullOrEmpty()) {
        return null
    }
    return apiKey
}
fun verifica_url(): String? {
    val url = dotenv["API_URL"]
    if (url.isNullOrEmpty()) {
        return null
    }
    return url
}

fun main() {
    SwingUtilities.invokeLater {
        val areaDeTexto = JTextArea()
        areaDeTexto.isEditable = false
        areaDeTexto.font = areaDeTexto.font.deriveFont(16f)
        areaDeTexto.text = "Iniciando a requisição para a API...\n\nAguarde, buscando dados..."

        val janela = JFrame("Timer de Requisição API")
        janela.setSize(600, 400)
        janela.defaultCloseOperation = JFrame.EXIT_ON_CLOSE
        janela.setLocationRelativeTo(null)
        janela.add(JScrollPane(areaDeTexto))
        janela.isVisible = true

        Thread {
            val apiKey = verifica_api_key()
            val url = verifica_url()
            var textoFinal: String

            if (apiKey != null && url != null) {
                var respostaDaApi: String
                val tempoDeExecucao: Long
                tempoDeExecucao = measureTimeMillis {
                    val (_, response, result) = Fuel.get(url)
                        .header("X-API-Key" to apiKey)
                        .responseString()

                    when (result) {
                        is Result.Success -> {
                            respostaDaApi = """
                                Requisição finalizada com SUCESSO!
                                
                                Status Code: ${response.statusCode}
                               
                            """.trimIndent()
                        }
                        is Result.Failure -> {
                            respostaDaApi = """
                                Requisição FALHOU!
                                
                                Status Code: ${response.statusCode}
                                
                                ------------------------------------------
                                Detalhes do Erro:
                                ------------------------------------------
                                ${result.getException().localizedMessage}
                           """.trimIndent()
                        }
                    }
                }
                textoFinal = "$respostaDaApi\n\n------------------------------------------\nTempo de execução: $tempoDeExecucao ms"

            } else {
                textoFinal = "ERRO FATAL: Verifique se as variáveis API_KEY e API_URL existem no seu arquivo .env"
            }
            SwingUtilities.invokeLater {
                areaDeTexto.text = textoFinal
                areaDeTexto.caretPosition = 0
            }
        }.start()
    }
}