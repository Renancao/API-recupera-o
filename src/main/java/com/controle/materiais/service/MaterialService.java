package com.controle.materiais.service;

import com.controle.materiais.model.Material;
import com.controle.materiais.repository.MaterialRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MaterialService {

    private final MaterialRepository repository;

    public MaterialService(MaterialRepository repository) {
        this.repository = repository;
    }

    public List<Material> findAll() { return repository.findAll(); }
    public Optional<Material> findById(Long id) { return repository.findById(id); }
    public Material save(Material material) { return repository.save(material); }
    public void delete(Long id) { repository.deleteById(id); }
}
