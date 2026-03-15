fun main(){
    println("Informe o ano em que você nasceu: ")
    val anoDeNascimento = readln().toInt()

    val anoAtual = 2026
    val idade = anoAtual - anoDeNascimento

    if(idade >= 16){
        println("Você poderá votar esse ano!")
    }
    else{
        println("Você não poderá votar esse ano.")
    }
}