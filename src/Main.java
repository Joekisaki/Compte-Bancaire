//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Création d'un compte
        Compte monCompte = new Compte("KISAKI", 50000.0);

        System.out.println("Titulaire initial :" + monCompte.getTitulaire());

        System.out.println("Etat initial :" + monCompte);

        monCompte.setTitulaire("Alice");
        System.out.println("Apres modification :" + monCompte.getTitulaire());
        // pour le solde

        System.out.println("solde initial :" + monCompte.getsolde());

        System.out.println("Etat initial :" + monCompte);

        monCompte.setSolde(50.0);
        System.out.println("Apres modification :" + monCompte.getsolde());

        // Affichage de l'objet (appelle implicitement toString())
        System.out.println(monCompte);
        // Affiche : Compte [titulaire=Evangelisteducode, solde=50000.0 FCFA]

        // Effectuer un dépôt
        monCompte.deposer(15000.0);
        System.out.println("Après dépôt : " + monCompte);

        // Effectuer un retrait
        monCompte.retrait(10000.0);
        System.out.println("Après retrait : " + monCompte);
    }
}