package com.example.banque.services;

import com.example.banque.dto.CompteDTO;
import java.util.List;

public interface CompteService {
    List<CompteDTO> findAll();
    CompteDTO findById(Long id);
    CompteDTO create(CompteDTO dto);
    CompteDTO update(Long id, CompteDTO dto);
    void delete(Long id);
}
