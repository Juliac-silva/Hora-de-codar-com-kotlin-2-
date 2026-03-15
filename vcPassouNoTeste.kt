fun main(){
    println("Informe o primeiro númmero: ")
    val n1 = readln().toDouble()
    println("Informe o segundo número: ")
    val n2 = readln().toDouble()
    println("Informe o terceiro número: ")
    val n3 = readln().toDouble()
    println("Informe o quarto número: ")
    val n4 = readln().toDouble()

    if (n1 > 0 && n1 < 10 && n2 > 0 && n2 < 10 && n3 > 0 && n3 < 10 && n4 > 0 && n4 < 10){
        val media = (n1 + n2 + n3 + n4) / 4
    println ("Sua média foi: $media")

    if (media > 5){
        println("Você passou no teste!")
    }
    else {
        println("Tente novamente.")
    }
    }
}