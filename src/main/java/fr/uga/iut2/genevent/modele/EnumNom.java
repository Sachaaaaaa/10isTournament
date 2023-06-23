package fr.uga.iut2.genevent.modele;

/**
 * Cette enumeration représente les noms des different matchs (finale, demie-finale,...)
 */
public enum EnumNom {
    /**
     * La finale
     */
    FINAL(1),
    /**
     * La demi-finale
     */
    DEMI(2),
    /**
     * Le quart de finale
     */
    QUART(4),
    /**
     * Les huitièmes de finale
     */
    HUITIEME(8),
    /**
     * Tours supérieurs au huitième de finale
     */
    TOUR(16);

    private final int nomIndex;

    private EnumNom(int nomIndex) { this.nomIndex = nomIndex; }

    public static EnumNom getNom(int nomIndex) {
        for (EnumNom nom : EnumNom.values()) {
            if (nom.nomIndex == nomIndex) return nom;
        }

        // Si le tour n'a pas été trouvé, prends la dernière valeur.
        var list = EnumNom.values();
        return list[list.length - 1];
    }
}