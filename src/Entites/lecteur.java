package Entites;

public class lecteur {
    private String nom;
    private String prenom;
    private String adress;
    private int age;

    public lecteur(String nom, String prenom, String adress, int age) {
        this.nom = nom;
        this.prenom = prenom;
        this.adress = adress;
        this.age = age;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "lecteur{" +
                "nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", adress='" + adress + '\'' +
                ", age=" + age +
                '}';
    }
}
