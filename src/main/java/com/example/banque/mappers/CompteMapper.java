package com.example.banque.mappers;

import com.example.banque.dto.CompteDTO;
import com.example.banque.entities.Compte;

public class CompteMapper {
    public static CompteDTO toDTO(Compte c) {
        if (c == null) return null;
        return new CompteDTO(c.getId(), c.getTitulaire(), c.getSolde());
    }

    public static Compte toEntity(CompteDTO dto) {
        if (dto == null) return null;
        Compte c = new Compte();
        c.setId(dto.getId());
        c.setTitulaire(dto.getTitulaire());
        c.setSolde(dto.getSolde());
        return c;
    }
}
