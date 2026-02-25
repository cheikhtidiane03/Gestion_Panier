package sn.cheikh.panierclient.Model;

import javax.persistence.*;

@Entity
@Table(name = "ligne_panier")
public class LignePanier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_produit", nullable = false)
    private Produit produit;

    @Column(name = "quantite")
    private int quantite;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_panier", nullable = false)
    private Panier panier;

    public LignePanier() {}

    public LignePanier(Produit produit, int quantite, Panier panier) {
        this.produit = produit;
        this.quantite = quantite;
        this.panier = panier;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Produit getProduit() { return produit; }
    public void setProduit(Produit produit) { this.produit = produit; }

    public int getQuantite() { return quantite; }
    public void setQuantite(int quantite) { this.quantite = quantite; }

    public Panier getPanier() { return panier; }
    public void setPanier(Panier panier) { this.panier = panier; }

    public double getSousTotal() {
        return produit != null ? produit.getPrix() * quantite : 0;
    }

    @Override
    public String toString() {
        return (produit != null ? produit.getLibelle() : "?") + " x" + quantite;
    }
}