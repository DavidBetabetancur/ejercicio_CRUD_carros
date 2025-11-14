package com.carros.carrosaut.controller;

import com.carros.carrosaut.dto.AutomovilDTO;
import com.carros.carrosaut.models.Automovil;
import com.carros.carrosaut.repository.AutomovilRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("API")
public class AutomovilController {

    @Autowired
    public AutomovilRepository repo;


    @GetMapping
    public List<AutomovilDTO> listarAutos(){
        List<Automovil> autos = repo.findAll();
        List<AutomovilDTO> autosdto = new ArrayList<>();

        for (Automovil a : autos){
            autosdto.add(new AutomovilDTO(a.getMarca(), a.getModelo(), a.getAñosalida()));
        }
        return autosdto;
    }

    @PostMapping
    public Automovil crearAuto(Automovil automovil){
        return repo.save(automovil);
    }

    @DeleteMapping("/{id}")
    public void borrarAuto(@PathVariable Long id){
        repo.deleteById(id);
    }

    @PutMapping("/{id}")
    public Automovil actualizarAuto(@PathVariable Long id, @RequestBody Automovil automovil){
        automovil.setId(id);
        return repo.save(automovil);
    }

}
