package com.controle.materiais.config;

import com.controle.materiais.model.Material;
import com.controle.materiais.model.Obra;
import com.controle.materiais.model.ObraMaterial;
import com.controle.materiais.repository.MaterialRepository;
import com.controle.materiais.repository.ObraRepository;
import com.controle.materiais.repository.ObraMaterialRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner init(MaterialRepository materialRepo, ObraRepository obraRepo, ObraMaterialRepository omRepo) {
        return args -> {
            Material m1 = new Material("Cimento");
            Material m2 = new Material("Areia");
            Material m3 = new Material("Brita");

            materialRepo.save(m1);
            materialRepo.save(m2);
            materialRepo.save(m3);

            Obra o1 = new Obra("Prédio A");
            Obra o2 = new Obra("Casa B");

            obraRepo.save(o1);
            obraRepo.save(o2);

            omRepo.save(new ObraMaterial(o1, m1, 50));
            omRepo.save(new ObraMaterial(o1, m2, 30));
            omRepo.save(new ObraMaterial(o2, m3, 20));
        };
    }
}
