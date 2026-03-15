fun main (){
    println("Informe um número: ")
    var numero = readln().toDouble()

    if(numero < 0){
        println("O número informado é negativo.")
    }
    else if (numero > 0){
        println("O número informado é positivo.")
    }
    else{
        println("O número informado é 0.")
    }
}