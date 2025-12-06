package com.example.banque.graphql;

import com.example.banque.dto.CompteDTO;
import com.example.banque.services.CompteService;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class CompteGraphQLController {

    private final CompteService service;

    public CompteGraphQLController(CompteService service) {
        this.service = service;
    }

    @QueryMapping
    public List<CompteDTO> comptes() {
        return service.findAll();
    }

    @QueryMapping
    public CompteDTO compteById(Long id) {
        return service.findById(id);
    }

    @MutationMapping
    public CompteDTO createCompte(CompteDTO input) {
        return service.create(input);
    }

}
