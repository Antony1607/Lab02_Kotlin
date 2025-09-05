package acuario
import kotlin.math.PI
open class Acuario(
    open var largo: Int = 100,
    open var ancho: Int = 20,
    open var alto: Int = 40
) {
    open var volumen: Int
        get() = (ancho * alto * largo) / 1000
        set(valor) {
            // Recalcula alto para alcanzar el volumen solicitado
            alto = (valor * 1000) / (ancho * largo)
        }
    open val forma: String = "rectángulo"
    open var agua: Double = 0.0
        get() = volumen * 0.9
    constructor(numeroDePeces: Int) : this() {
        val tanqueCm3 = numeroDePeces * 2000 * 1.1  // 2000 cm^3/pez + 10%
        alto = (tanqueCm3 / (largo * ancho)).toInt()
    }
    fun imprimirTamano() {
        println(forma)
        println("Ancho: $ancho cm  Largo: $largo cm  Alto: $alto cm")
        println("Volumen: ${volumen} L  Agua: ${"%.2f".format(agua)} L  (${("%.2f".format(agua / volumen * 100.0))}% lleno)")
        println()
    }
}
class TanqueTorre(
    override var alto: Int,
    var diametro: Int
) : Acuario(alto = alto, ancho = diametro, largo = diametro) {
    override var volumen: Int
        get() {
            val r = diametro / 2.0
            val cm3 = PI * r * r * alto
            return (cm3 / 1000.0).toInt()
        }
        set(valor) {
            val r = diametro / 2.0
            // h = (volumen_L * 1000) / (π * r^2)
            alto = ((valor * 1000.0) / (PI * r * r)).toInt()
        }
    override val forma: String = "cilindro"
    override var agua: Double = 0.0
        get() = volumen * 0.8
}
