fun main(){
    var continuar: String
    do{

    println("Informe o primeiro número: ")
    val n1 = readln().toDouble()
    println("Informe o segundo número: ")
    val n2 = readln().toDouble()
    println("Informe o terceiro número: ")
    val n3 = readln().toDouble()
    println("Informe o quarto número: ")
    val n4 = readln().toDouble()

    var maior = n1
    if (n2 > maior) maior = n2
    if (n3 > maior) maior = n3
    if (n4 > maior) maior = n4
    else {
        println("Valor Incorreto! Tente novamente.")
    }

    println("O primeiro valor é: $n1")
    println("O último número é: $n4")
    println("O maior número é igual a: $maior")
    println("Deseja continuar? (S/N)")
    continuar = readln()

    }while (continuar.uppercase() == "S")
}