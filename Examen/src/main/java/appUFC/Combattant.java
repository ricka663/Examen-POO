package appUFC;

import java.util.ArrayList;
import java.util.List;

public class Combattant {
    private String id;
    private String nom;
    private String prenom;
    private String nomCombattant;
    private double poid;
    private List<String> titres;
    private int victoire;
    private int defaite;
    private int egalite;
    private String titre;

    public Combattant(String id, String nom, String prenom, String nomCombattant, double poid, List<String> titre) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.nomCombattant = nomCombattant;
        this.poid = poid;
        this.titres = new ArrayList<>();
    }

    public void ajouterTitre() {
        titres.add(titre);
    }
    public void vicoire() {
        victoire++;
    }
    public void egalite() {
        egalite++;
    }

    public void defaite() {
        defaite++;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNomCombattant() {
        return nomCombattant;
    }

    public void setNomCombattant(String nomCombattant) {
        this.nomCombattant = nomCombattant;
    }

    public double getPoid() {
        return poid;
    }

    public void setPoid(double poid) {
        this.poid = poid;
    }

    public List<String> getTitre() {
        return titres;
    }

    public void setTitre(List<String> titre) {
        this.titres = titre;
    }

    public int getVictoire() {
        return victoire;
    }

    public void setVictoire(int victoire) {
        this.victoire = victoire;
    }

    public int getDefaite() {
        return defaite;
    }

    public void setDefaite(int defaite) {
        this.defaite = defaite;
    }

    public int getEgalite() {
        return egalite;
    }

    public void setEgalite(int egalite) {
        this.egalite = egalite;
    }

    @Override
    public String toString() {
        return nomCombattant + "( "+ nom + " " + prenom + ")";
    }
}
