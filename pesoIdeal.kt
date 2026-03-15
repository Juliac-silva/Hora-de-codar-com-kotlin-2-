fun main(){
    println("Informe sua altura: ")
    val altura = readln().toDouble()

    println("Informe seu gênero: (1: Feminino | 2: Masculino)")
    val genero = readln().toInt()

    var pesoIdeal = 0.0

    if(genero == 1){
        pesoIdeal = (62.1 * altura) - 44.7
        println("Seu peso ideal é: $pesoIdeal")
    }

    else if (genero == 2){
        pesoIdeal = (72.7 * altura) - 58
        println("Seu peso ideal é: $pesoIdeal")
    }
    else {
        println("Opção de gênero inválida!")
    }
}