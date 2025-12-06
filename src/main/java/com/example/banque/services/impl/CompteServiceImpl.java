package com.example.banque.services.impl;

import com.example.banque.dto.CompteDTO;
import com.example.banque.entities.Compte;
import com.example.banque.mappers.CompteMapper;
import com.example.banque.repositories.CompteRepository;
import com.example.banque.services.CompteService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CompteServiceImpl implements CompteService {

    private final CompteRepository repository;

    public CompteServiceImpl(CompteRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<CompteDTO> findAll() {
        return repository.findAll().stream().map(CompteMapper::toDTO).collect(Collectors.toList());
    }

    @Override
    public CompteDTO findById(Long id) {
        Optional<Compte> opt = repository.findById(id);
        return opt.map(CompteMapper::toDTO).orElse(null);
    }

    @Override
    public CompteDTO create(CompteDTO dto) {
        Compte e = CompteMapper.toEntity(dto);
        e.setId(null);
        Compte saved = repository.save(e);
        return CompteMapper.toDTO(saved);
    }

    @Override
    public CompteDTO update(Long id, CompteDTO dto) {
        return repository.findById(id).map(existing -> {
            existing.setTitulaire(dto.getTitulaire());
            existing.setSolde(dto.getSolde());
            return CompteMapper.toDTO(repository.save(existing));
        }).orElse(null);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
