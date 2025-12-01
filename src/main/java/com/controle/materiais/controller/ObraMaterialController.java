package com.controle.materiais.controller;

import com.controle.materiais.model.ObraMaterial;
import com.controle.materiais.service.ObraMaterialService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/obra-material")
public class ObraMaterialController {

    private final ObraMaterialService service;

    public ObraMaterialController(ObraMaterialService service) {
        this.service = service;
    }

    @GetMapping
    public List<ObraMaterial> all() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ObraMaterial> get(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ObraMaterial create(@RequestBody ObraMaterial om) {
        return service.save(om);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ObraMaterial> update(@PathVariable Long id, @RequestBody ObraMaterial om) {
        return service.findById(id)
                .map(o -> {
                    o.setObra(om.getObra());
                    o.setMaterial(om.getMaterial());
                    o.setQuantidade(om.getQuantidade());
                    return ResponseEntity.ok(service.save(o));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
