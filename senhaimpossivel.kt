 data class Requisito(
    val mensagemErro: String,
    val validacao: (String) -> Boolean
)

class ValidadorSenha {
    val requisitos = listOf(
        Requisito("❌ Senha deve ter mais de 8 caracteres")
        { senha -> senha.length > 8 },

        Requisito("❌ Senha deve conter pelo menos uma letra maiúscula")
        { senha -> senha.any { it.isUpperCase() } },

        Requisito("❌ Senha deve conter pelo menos um número")
        { senha -> senha.any { it.isDigit() } },

        Requisito("❌ Senha não pode conter 'senha' ou '1234'")
        { senha -> !senha.lowercase().contains("senha") && !senha.contains("1234") },

        Requisito("❌ Senha deve conter um caractere especial (!@#\$%¨&*)")
        { senha -> senha.any { it in "!@#\$%¨&*" } },

        Requisito("❌ Senha não pode começar com letra ")
        { senha -> !senha.first().isLetter() },

        Requisito("❌ Senha deve ter exatamente 3 números ")
        { senha -> senha.count { it.isDigit() } == 3 },

        Requisito("❌ Senha não pode terminar em número ")
        { senha -> !senha.last().isDigit() },

        Requisito("❌ Senha deve ter comprimento primo (11, 13, 17...)")
        { senha -> ePrimo(senha.length) },

        Requisito("❌ Soma dos dígitos deve ser par")
        { senha -> senha.filter { it.isDigit() }.sumOf { it.digitToInt() } % 2 == 0 },
    )

    fun validar(senha: String): Requisito? {
        for (requisito in requisitos) {
            if (!requisito.validacao(senha)) {
                return requisito
            }
        }
        return null
    }

    private fun ePrimo(n: Int): Boolean {
        if (n < 2) return false
        return (2..Math.sqrt(n.toDouble()).toInt()).none { n % it == 0 }
    }
}

fun main() {
    val validador = ValidadorSenha()
    var senha: String

    do {
        print("\n🔐 Digite sua senha: ")
        senha = readln()

        val erro = validador.validar(senha)

        if (erro != null) {
            println(erro.mensagemErro)
        }

    } while (validador.validar(senha) != null)

    println("\n✅ Senha aceita! Parabéns, você é um gênio.")
}
