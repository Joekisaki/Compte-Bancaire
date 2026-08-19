/**
 * la classe {@code compte} permet de representer un compte bancaire simple
 * <p>Un Compte est caractérisé par <br>
 * <ul>
 *     <li>Un titulaire (nom du proprietaire)</li>
 *     <li>Un solde (montant disponible dans le compte)</li>
 * </ul>
 * </p>
 * <p>
 *     Cette classe permet d'effectuer des operations de depot, retrait, transfert dans un compte
 * </p>
 * @Author Evangelisteducode
 * @version 1.0
 */

public class Compte {
    /**
     * nom    titulaire du compte
     */
    private String titulaire;

    /**Solde courant du compte en FCFA*/
    private double solde;

    /**
     * Constructeur de la classe{@code compte}.
     * <p>
     *      Cree un compte bancaire avec un constructoeur et un solde initialise
     * </p>
     * @param titulaire : proprietaire du compte
     * @param solde : montant initiale lors de la creation du compte
     * @throws IllegalArgumentException si le titulaire du compte est null ou vide ou di le solde < 0
     */
    public Compte(String titulaire, double solde){

        if (titulaire == null || titulaire.trim().isEmpty()){
            throw new IllegalArgumentException("Le titulaire ne peut pas etre vide");
        }
        if (solde < 0 ){
            throw new IllegalArgumentException("Le solde ne doit pas etre negatif");
        }

        this.titulaire = titulaire;
        this.solde = solde;
    }

    /**
     * return le nom du titulaire du compte
     *
     * @return le nom du titulaire
     */
    public String getTitulaire() {
        return titulaire;
    }

    /**
     * Modifier le proprietaire du compte
     *
     * @param titulaire : Nouveau nom du titulaire du compte
     */
    public void setTitulaire(String titulaire) {
        this.titulaire = titulaire;
    }
    /**
     * Return le solde actuel du compte
     *
     * @return le solde actuel du compte
     */
    public double getsolde() {
        return solde;
    }

    /**
     * Modifie le solde du compte courant
     *
     * @param solde : Nouveau solde du compte
     */
    public void setSolde(double solde) {
        this.solde = solde;
    }

    /**
     * effectuer un depot sur notre compte
     *
     *<p>
     *     le montant deposer est ajouter au solde du compte
     *</p>
     *
     *
     * @param montant a deposer (doit etre > 0)
     */
    public  void deposer(double montant){
        solde += montant;
    }

    /**
     * effectuer un retrait sur votre compte
     *
     * <p>
     *     le montant retirer est retirer du solde du compte
     * </p>
     *
     *
     * @param montant a retirer doit être < solde
     */
    public void retrait(double montant){
        if (montant <= 0 || montant > solde){
            throw new IllegalArgumentException("le montant demander n'est pas suffisant ");
        }else {
            solde -= montant;
            System.out.println("le nouveau solde est de:"+ solde);
        }
    }

    /**
     * Retourne une représentation textuelle du compte bancaire.
     *
     * @return une chaîne contenant le titulaire et le solde du compte
     */
    @Override
    public String toString(){
        return "Compte [titulaire=" + titulaire + ", solde=" + solde + " FCFA]";
    }

    /**
     * utiliser la classe IllegalArgumentException pour vous rassurez que:
     * le titulaire n'est null et le solde n'est pas negatif de meme que dans les methode get et set
     * NB: utiliser @throws pour la documentation des exceptions dans la methode deposer (double montant>0)
     * ecrire la methode retirer(double montant<solde)
     * ajouter la methode toString et gerer le main
     */
}
