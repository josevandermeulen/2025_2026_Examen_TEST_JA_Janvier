package be.vinci.question1;

public class Planete {
    private String nom;
    private double masse;
    private double rayon;
    private double distanceDuSoleil;

    public Planete(String nom, double masse, double rayon, double distanceDuSoleil) {
        this.nom = nom;
        this.masse = masse;
        this.rayon = rayon;
        this.distanceDuSoleil = distanceDuSoleil;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public double getMasse() {
        return masse;
    }

    public void setMasse(double masse) {
        this.masse = masse;
    }

    public double getRayon() {
        return rayon;
    }

    public void setRayon(double rayon) {
        this.rayon = rayon;
    }

    public double getDistanceDuSoleil() {
        return distanceDuSoleil;
    }

    public void setDistanceDuSoleil(double distanceDuSoleil) {
        this.distanceDuSoleil = distanceDuSoleil;
    }

    @Override
    public String toString() {
        return "Planet{" +
                "nom='" + nom + '\'' +
                ", masse=" + masse +
                ", rayon=" + rayon +
                ", distanceDuSoleil=" + distanceDuSoleil +
                '}';
    }
}
