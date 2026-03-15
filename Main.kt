fun main(){
    var continuar : String

    do {
    println("Informe o primeiro valor: ")
    val n1 = readln().toDouble()
    println("Informe o segundo valor: ")
    val n2 = readln().toDouble()
    println("Informe o terceiro valor: ")
    val n3 = readln().toDouble()

    if(n1 > n2 && n1 > n3){
        println("O maior número é: $n1")
    }
    else if (n2> n1 && n2 > n3){
        println("O maior número é: $n2")
    }
    else if (n3 > n1 && n3 > n2){
        println("O maior número é: $n3")
    }
    else {
        println("Valor invalido!")
    }

    println("Deseja comparar novos números? (S/N)")
        continuar = readln()
    } while (continuar.uppercase() == "S")

}