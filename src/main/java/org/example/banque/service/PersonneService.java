package org.example.banque.service;


import org.example.banque.entity.Personne;
import org.example.banque.repository.PersonneRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class PersonneService {

    private final PersonneRepository personneRepository;

    public PersonneService(PersonneRepository personneRepository) {
        this.personneRepository = personneRepository;
    }

    public List<Personne> getAllPersonnes() {
        return personneRepository.findAll();
    }

    public Personne ajouterPersonne(Personne personne) {
        if (personne.getSolde() == null) {
            personne.setSolde(BigDecimal.ZERO);
        }
        return personneRepository.save(personne);
    }

    @Transactional
    public String depot(String numeroCompte, BigDecimal montant) {
        if (montant.compareTo(BigDecimal.ZERO) <= 0) {
            return "Le montant doit être supérieur à 0";
        }

        Personne personne = personneRepository.findByNumeroCompte(numeroCompte)
                .orElseThrow(() -> new RuntimeException("Compte introuvable"));

        personne.setSolde(personne.getSolde().add(montant));
        return "Dépôt effectué avec succès";
    }

    @Transactional
    public String retrait(String numeroCompte, BigDecimal montant) {
        if (montant.compareTo(BigDecimal.ZERO) <= 0) {
            return "Le montant doit être supérieur à 0";
        }

        Personne personne = personneRepository.findByNumeroCompte(numeroCompte)
                .orElseThrow(() -> new RuntimeException("Compte introuvable"));

        if (personne.getSolde().compareTo(montant) < 0) {
            return "Solde insuffisant pour effectuer le retrait";
        }

        personne.setSolde(personne.getSolde().subtract(montant));
        return "Retrait effectué avec succès";
    }

    @Transactional
    public String virement(String compteSource, String compteDestination, BigDecimal montant) {
        if (montant.compareTo(BigDecimal.ZERO) <= 0) {
            return "Le montant doit être supérieur à 0";
        }

        if (compteSource.equals(compteDestination)) {
            return "Le compte source et destination doivent être différents";
        }

        Personne source = personneRepository.findByNumeroCompte(compteSource)
                .orElseThrow(() -> new RuntimeException("Compte source introuvable"));

        Personne destination = personneRepository.findByNumeroCompte(compteDestination)
                .orElseThrow(() -> new RuntimeException("Compte destination introuvable"));

        if (source.getSolde().compareTo(montant) < 0) {
            return "Solde insuffisant pour effectuer le virement";
        }

        source.setSolde(source.getSolde().subtract(montant));
        destination.setSolde(destination.getSolde().add(montant));

        return "Virement effectué avec succès";
    }
}
