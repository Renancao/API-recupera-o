package com.controle.materiais.service;

import com.controle.materiais.model.ObraMaterial;
import com.controle.materiais.repository.ObraMaterialRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ObraMaterialService {

    private final ObraMaterialRepository repository;

    public ObraMaterialService(ObraMaterialRepository repository) { this.repository = repository; }

    public List<ObraMaterial> findAll() { return repository.findAll(); }
    public Optional<ObraMaterial> findById(Long id) { return repository.findById(id); }
    public ObraMaterial save(ObraMaterial om) { return repository.save(om); }
    public void delete(Long id) { repository.deleteById(id); }
}
