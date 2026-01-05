package be.vinci.question1;

import java.util.ArrayList;
import java.util.List;

public class ConstellationMain {
    private String nom;
    private final List<Planete> planetes;

    public ConstellationMain(String nom) {
        this.nom = nom;
        this.planetes = new ArrayList<>();
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public List<Planete> getPlanetes() {
        return planetes;
    }

    public void ajouterPlanete(Planete planete) {
        planetes.add(planete);
    }

    // Méthode à compléter
    public void afficherPlanetes() {
        // TODO: Compléter cette méthode
        throw new UnsupportedOperationException("Not yet implemented");
    }

    public static void main(String[] args) {
        ConstellationMain constellation = new ConstellationMain("Système Solaire");
        
        Planete terre = new Planete("Terre", 5.972e24, 6371, 149.6e6);
        Planete mars = new Planete("Mars", 6.39e23, 3389, 227.9e6);
        
        constellation.ajouterPlanete(terre);
        constellation.ajouterPlanete(mars);
        
        constellation.afficherPlanetes();
    }
}
