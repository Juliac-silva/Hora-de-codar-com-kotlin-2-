//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
println("Informe o primeiro número: ")
    val n1 = readln().toDouble()
    println("Informe o segundo número: ")
    val n2 = readln().toDouble()
    if (n1 < n2){
        println("O maior número é: $n2")
    }
    else if (n2 < n1){
        println("O maior número é: $n1")
    }
    else {
        println("O dois números são iguais!")
    }
}