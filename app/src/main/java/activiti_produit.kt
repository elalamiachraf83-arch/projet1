
open class Produit(
    var numero: Int,
    var libelle: String,
    var poids: Double,
    var prix: Double
) {

    open fun afficher() {
        println("Numéro : $numero")
        println("Libellé : $libelle")
        println("Poids : $poids")
        println("Prix : $prix")
    }

    fun getPrice(): Double {
        return prix
    }
}
fun estNouveau():Boolean{
    val osVersion = null
    val version= osVersion.split(' ')[1].toInt()
    return version >14
}
