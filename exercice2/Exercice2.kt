open class Produit(val numero: Int, val libelle: String, val poids: Double, val prix: Double) {

    open fun afficher() {
        println("Numero: $numero, Libelle: $libelle, Poids: $poids, Prix: $prix")
    }

    fun getPrice(): Double {
        return prix
    }
}

fun main() {
    val p = Produit(1, "Clavier", 0.5, 80.0)
    p.afficher()
    println(p.getPrice())
}
