package fr.uga.iut2.genevent.modele;

/**
 * Cette enumeration représente les noms des different matchs (final, deli-final,...)
 */
public enum EnumNom {
    FINAL(1),
    DEMI(2),
    QUART(3),
    HUITIEME(4),
    TOUR4(5),
    TOUR3(6),
    TOUR2(7),
    TOUR1(8);

    private final int nomIndex;

    private EnumNom(int nomIndex) { this.nomIndex = nomIndex; }

    public static EnumNom getNom(int nomIndex) {
        for (EnumNom nom : EnumNom.values()) {
            if (nom.nomIndex == nomIndex) return nom;
        }
        throw new IllegalArgumentException("Nom pas trouvé (" + nomIndex + ")");
    }
}