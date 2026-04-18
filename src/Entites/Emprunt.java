package Entites;

import java.util.Date;

public class Emprunt {
    private Date dateemprunt;
    private livre livre;
    private String  lector;
    private int delai;
    private int nblivrel;

    public Emprunt(Date dateemprunt, Entites.livre livre, String lector, int delai, int nblivrel) {
        this.dateemprunt = dateemprunt;
        this.livre = livre;
        this.lector = lector;
        this.delai = delai;
        this.nblivrel = nblivrel;
    }

    @Override
    public String toString() {
        return "Emprunt{" +
                "dateemprunt=" + dateemprunt +
                ", livre=" + livre +
                ", lector='" + lector + '\'' +
                ", delai=" + delai +
                ", nblivrel=" + nblivrel +
                '}';
    }

    public Date getDateemprunt() {
        return dateemprunt;
    }

    public void setDateemprunt(Date dateemprunt) {
        this.dateemprunt = dateemprunt;
    }

    public Entites.livre getLivre() {
        return livre;
    }

    public void setLivre(Entites.livre livre) {
        this.livre = livre;
    }

    public String getLector() {
        return lector;
    }

    public void setLector(String lector) {
        this.lector = lector;
    }

    public int getDelai() {
        return delai;
    }

    public void setDelai(int delai) {
        this.delai = delai;
    }

    public int getNblivrel() {
        return nblivrel;
    }

    public void setNblivrel(int nblivrel) {
        this.nblivrel = nblivrel;
    }
}
