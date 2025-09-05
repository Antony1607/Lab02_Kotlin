package acuario

fun crearPeces() {
    val tiburon = Tiburon()
    val pezPayaso = PezPayaso()
    println("Tiburón: ${tiburon.color}")
    println("Pez Payaso: ${pezPayaso.color}")
    tiburon.comer()
    pezPayaso.comer()
}


fun main() {
    // Llama a la demo de peces (punto 10)
    crearPeces()
}
