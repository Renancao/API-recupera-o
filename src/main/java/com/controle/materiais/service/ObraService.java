package com.controle.materiais.service;

import com.controle.materiais.model.Obra;
import com.controle.materiais.repository.ObraRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ObraService {

    private final ObraRepository repository;

    public ObraService(ObraRepository repository) { this.repository = repository; }

    public List<Obra> findAll() { return repository.findAll(); }
    public Optional<Obra> findById(Long id) { return repository.findById(id); }
    public Obra save(Obra obra) { return repository.save(obra); }
    public void delete(Long id) { repository.deleteById(id); }
}
