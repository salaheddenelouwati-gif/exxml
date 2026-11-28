open class Produit(val numero: Int, val libelle: String, val poids: Double, val prix: Double) {

    open fun afficher() {
        println("Numero: $numero, Libelle: $libelle, Poids: $poids, Prix: $prix")
    }

    fun getPrice(): Double {
        return prix
    }
}

class Telephone(
    numero: Int,
    libelle: String,
    poids: Double,
    prix: Double,
    val tailleEcran: Double,
    val osVersion: String
) : Produit(numero, libelle, poids, prix) {

    override fun afficher() {
        super.afficher()
        println("Taille ecran: $tailleEcran, OS: $osVersion")
    }

    fun estNouveau(): Boolean {
        val version = osVersion.split(" ")[1].toInt()
        return version >= 14
    }
}

fun main() {
    val produits = ArrayList<Produit>()
    produits.add(Produit(1, "Clavier", 0.5, 80.0))
    produits.add(Telephone(2, "Samsung", 0.2, 3500.0, 6.4, "Android 14"))
    produits.add(Telephone(3, "Redmi", 0.19, 1200.0, 6.5, "Android 11"))

    for (p in produits) {
        p.afficher()
    }

    val tel = Telephone(4, "Pixel", 0.2, 5000.0, 6.1, "Android 15")
    println(tel.estNouveau())

    val produit = produits.find { it.getPrice() > 100.0 }
    produit?.afficher()
}
