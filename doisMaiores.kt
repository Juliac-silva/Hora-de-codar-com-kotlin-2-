fun main (){
    var continuar: String

    do{
    println("Informe o primeiro número: ")
    val n1 = readln().toDouble()

    println("Informe o segundo número: ")
    val n2 = readln().toDouble()

    println("Informe o terceiro número: ")
    val n3 = readln().toDouble()

        var soma: Double

        if (n1 < n2 && n1 < n3){
            soma = n2 + n3
            println("O resultado é igual a: $soma")
        }
        else if (n2 < n1 && n2 < n3){
            soma = n1 + n3
            println("O resultado é igual a: $soma")
        }
        else if (n3 < n1 && n3 < n2){
            soma = n1 + n2
            println("O resultado é igual a: $soma")
        }
        else {
            println("Valor Invalido! Tente novamente")
        }
        println("Deseja continuar? (S/N)")
        continuar = readln()
    } while (continuar.uppercase() == "S")
}