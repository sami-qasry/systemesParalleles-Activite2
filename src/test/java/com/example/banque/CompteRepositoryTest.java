package com.example.banque;

import com.example.banque.entities.Compte;
import com.example.banque.repositories.CompteRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class CompteRepositoryTest {

    @Autowired
    private CompteRepository repository;

    @Test
    void saveAndFind() {
        Compte c = new Compte(null, "Alice", 1000.0, null);
        Compte saved = repository.save(c);
        assertThat(saved.getId()).isNotNull();
        Compte found = repository.findById(saved.getId()).orElse(null);
        assertThat(found).isNotNull();
        assertThat(found.getTitulaire()).isEqualTo("Alice");
    }
}
