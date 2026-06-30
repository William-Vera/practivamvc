package com.mvc.mvc.service;

import com.mvc.mvc.entity.Autor;
import com.mvc.mvc.repository.AutorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutorService {

    @Autowired
    private AutorRepository autorRepository;

    public List<Autor> listar(){
        return autorRepository.findAll();
    }

    public Autor guardar(Autor autor){
        return autorRepository.save(autor);
    }

    public Autor actualizar(Long id, Autor autor){
        Autor existente=autorRepository.findById(id).orElseThrow();
        existente.setNombre(autor.getNombre());
        existente.setNacionalidad(autor.getNacionalidad());
        return  autorRepository.save(existente);
    }

    public void eliminar(Long id) {
        Autor existe = autorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Autor no encontrado"));

        autorRepository.delete(existe);
    }

    public Autor buscarPorId(Long id) {
        return autorRepository.findById(id).orElseThrow();
    }
}
