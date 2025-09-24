package packagetp1;

public class Employe {
    // données
    // crée Employe dehors dun constructeur pour assurer son existence si le objet parent est détruit
    private String nom;
    private String numero;
    private double salaireHoraire;
    private double nbreHeuresSemaine;
    private int anciennete;

    // constante(s): static final UPPER_SNAKE_CASE
    // EX: public static final int UNE_CONSTANTE = 3;

    // méthode constructeur
    public Employe(String nom, String numero, double salaireHoraire, double nbreHeuresSemaine, int anciennete) {
        this.nom = nom;
        this.numero = numero;
        this.salaireHoraire = salaireHoraire;
        this.nbreHeuresSemaine = nbreHeuresSemaine;
        this.anciennete = anciennete;
    }

    private double salaireBrut(double salaireHoraire, double nbreHeuresSemaine) {
        return salaireHoraire * nbreHeuresSemaine;
    }

    public double salaireNetAvantImpot(double salaireBrut) {
        double assurance = 11.1;
        double pension = 1.36;
        int cotisationSyndicale = 20;
        double salaireAvantImpot;
        salaireAvantImpot = salaireBrut - ((salaireBrut * assurance) + (salaireBrut *pension) +(salaireBrut * cotisationSyndicale));

        if (salaireAvantImpot <= 0) {
            return 0;
        } else { return salaireAvantImpot; }
    }

    private double impotFederal(double salaireNetAvantImpot) {
        return salaireNetAvantImpot * 0.19;
    }

    private double impotProvincial(double salaireNetAvantImpot) {
        return salaireNetAvantImpot * 0.20;
    }

    public double salaireNetApresImpot(double salaireAvantImpot) {
        return salaireAvantImpot - ((impotFederal(salaireAvantImpot)) + (impotProvincial(salaireAvantImpot)));
    }
}