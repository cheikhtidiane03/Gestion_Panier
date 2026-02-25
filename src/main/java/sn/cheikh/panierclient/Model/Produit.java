package sn.cheikh.panierclient.Model;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "produit")
public class Produit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "quantite")
    private int quantite;

    @Column(name = "prix")
    private double prix;

    @Column(name = "date_peremption")
    private LocalDate datePeremption;

    public Produit() {}

    public Produit(String libelle, int quantite, double prix, LocalDate datePeremption) {
        this.libelle = libelle;
        this.quantite = quantite;
        this.prix = prix;
        this.datePeremption = datePeremption;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getLibelle() { return libelle; }
    public void setLibelle(String libelle) { this.libelle = libelle; }

    public int getQuantite() { return quantite; }
    public void setQuantite(int quantite) { this.quantite = quantite; }

    public double getPrix() { return prix; }
    public void setPrix(double prix) { this.prix = prix; }

    public LocalDate getDatePeremption() { return datePeremption; }
    public void setDatePeremption(LocalDate datePeremption) { this.datePeremption = datePeremption; }

    @Override
    public String toString() {
        return libelle + " - " + prix + " FCFA";
    }
}