data class Produto(var nome: String, var preco: Double)

fun main() {
    val lista = mutableListOf<Produto>()

    while (true) {
        println("\n===== LISTA DE SUPERMERCADO =====")
        println("1 - Adicionar produto")
        println("2 - Remover produto")
        println("3 - Alterar preço")
        println("4 - Listar produtos")
        println("0 - Sair")
        print("Escolha uma opção: ")

        val opcao = readLine()?.toIntOrNull()

        when (opcao) {
            1 -> adicionarProduto(lista)
            2 -> removerProduto(lista)
            3 -> alterarPreco(lista)
            4 -> listarProdutos(lista)
            0 -> {
                println("Saindo...")
                return
            }
            else -> println("Opção inválida!")
        }
    }
}

fun adicionarProduto(lista: MutableList<Produto>) {
    print("Nome do produto: ")
    val nome = readLine() ?: ""

    print("Preço do produto: ")
    val preco = readLine()?.toDoubleOrNull()

    if (preco != null) {
        lista.add(Produto(nome, preco))
        println("Produto adicionado com sucesso!")
    } else {
        println("Preço inválido!")
    }
}

fun removerProduto(lista: MutableList<Produto>) {
    listarProdutos(lista)

    print("Digite o número do produto para remover: ")
    val index = readLine()?.toIntOrNull()?.minus(1)

    if (index != null && index in lista.indices) {
        lista.removeAt(index)
        println("Produto removido!")
    } else {
        println("Índice inválido!")
    }
}

fun alterarPreco(lista: MutableList<Produto>) {
    listarProdutos(lista)

    print("Digite o número do produto: ")
    val index = readLine()?.toIntOrNull()?.minus(1)

    if (index != null && index in lista.indices) {
        print("Novo preço: ")
        val novoPreco = readLine()?.toDoubleOrNull()

        if (novoPreco != null) {
            lista[index].preco = novoPreco
            println("Preço atualizado!")
        } else {
            println("Preço inválido!")
        }
    } else {
        println("Índice inválido!")
    }
}

fun listarProdutos(lista: List<Produto>) {
    if (lista.isEmpty()) {
        println("Lista vazia!")
        return
    }

    println("\n--- Produtos ---")
    lista.forEachIndexed { i, produto ->
        println("${i + 1}. ${produto.nome} - R$ ${produto.preco}")
    }
}