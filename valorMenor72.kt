fun main (){
    println("Informe o primeiro número: ")
    val n1 = readln().toDouble()
    println("Informe o segundo número: ")
    val n2 = readln().toDouble()
    println("Informe o terceiro número: ")
    val n3 = readln().toDouble()
    println("Informe o quarto número: ")
    val n4 = readln().toDouble()
    println("Informe o quinto número: ")
    val n5 = readln().toDouble()
    println("Informe o sexto número: ")
    val n6 = readln().toDouble()

    val todosOsNumeros = listOf(n1, n2, n3, n4, n5, n6)
    var soma = 0.0

    if (n1 < 72) {
        soma += n1
    }
    if (n2 < 72) {
        soma += n2
    }
    if (n3 < 72){
        soma += n3
    }
    if (n4 < 72){
        soma += n4
    }
    if (n5 < 72){
        soma += n5
    }
    if (n6 < 72){
        soma += n6
    }
    println("\nOs números que você informou foram: $todosOsNumeros")
    println("A soma dos números inferiores a 72 é: $soma")
}