package com.example.banque.projections;

import com.example.banque.entities.Compte;
import org.springframework.data.rest.core.config.Projection;

@Projection(name = "summary", types = {Compte.class})
public interface CompteProjection {
    Long getId();
    String getTitulaire();
    Double getSolde();
}
