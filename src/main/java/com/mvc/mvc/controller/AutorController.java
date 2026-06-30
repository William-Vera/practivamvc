package com.mvc.mvc.controller;

import com.mvc.mvc.entity.Autor;
import com.mvc.mvc.service.AutorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/autores")
@CrossOrigin(origins = "http://localhost:3000")
public class AutorController {
    @Autowired
    AutorService autorService;

    @GetMapping
    public List<Autor> listar(){
        return autorService.listar();
    }

    @GetMapping("/{id}")
    public Autor buscar(@PathVariable Long id){
        return autorService.buscarPorId(id);
    }

    @PostMapping
    public Autor guardar(@RequestBody Autor autor) {
        return autorService.guardar(autor);
    }

    @PutMapping("/{id}")
    public  Autor actualizar(@PathVariable Long id, @RequestBody Autor autor){
        return  autorService.actualizar(id, autor);

    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        autorService.eliminar(id);
    }
}
