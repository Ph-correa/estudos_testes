fun main() {
    var palavra = StringBuilder()
    var chave: Int = 4
    var escolha: Int =0

    while (true) {
        println("Escreva algo:")
        palavra.append(readln())

        println("1 para cifrar || 2 para descifrar")
        escolha = readln().toInt()
        when (escolha) {
            1 -> println("${cifrar(palavra,chave)}")
            2 -> println("${descifrar(palavra,chave)}")
            else -> break
        }
        palavra.clear()
    }
}
fun cifrar(a: StringBuilder , b: Int): StringBuilder{
    var cifrado = StringBuilder()
    var nova: Char
    for (i in a){
        nova = (i + b).toChar()
        cifrado.append(nova)
    }
    return cifrado
}
fun descifrar(a: StringBuilder , b: Int): StringBuilder{
    var palavra = StringBuilder()
    var nova: Char
    for (i in a){
        nova = (i - b).toChar()
        palavra.append(nova)
    }
    return palavra
}