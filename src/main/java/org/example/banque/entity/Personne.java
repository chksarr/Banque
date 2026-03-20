package org.example.banque.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Entity
@Table(name = "personne")
public class Personne {

    @Id
    @

            GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    private String nom;

    @Column(name = "numero_compte", unique = true, nullable = false)
    private String numeroCompte;

    @Column(nullable = false)
    private BigDecimal solde = BigDecimal.ZERO;

    public Personne() {
    }

    public Personne(String nom, String numeroCompte, BigDecimal solde) {
        this.nom = nom;
        this.numeroCompte = numeroCompte;
        this.solde = solde;
    }

    public void setNumeroCompte(String numeroCompte) {
        this.numeroCompte = numeroCompte;
    }

    public void setSolde(BigDecimal solde) {
        this.solde = solde;
    }
}
