package org.example.banque.repository;


import org.example.banque.entity.Personne;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.Optional;

public interface PersonneRepository extends JpaRepository<Personne, Long> {
    Optional<Personne> findByNumeroCompte(String numeroCompte);
}
