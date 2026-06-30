package com.mvc.mvc.service;


import com.mvc.mvc.entity.Libro;
import com.mvc.mvc.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LibroService {
    @Autowired
    LibroRepository libroRepository;

    public List<Libro> listar(){
        return  libroRepository.findAll();
    }

    public Optional<Libro> buscarPorId(Long id) {
        return libroRepository.findById(id);
    }

    public Libro guardar(Libro libro){
        return  libroRepository.save(libro);
    }

    public Libro actualizar(Long id, Libro libro) {

        Libro existente = libroRepository.findById(id).orElseThrow();

        existente.setTitulo(libro.getTitulo());
        existente.setIsbn(libro.getIsbn());
        existente.setAnio(libro.getAnio());
        existente.setStock(libro.getStock());
        existente.setAutor(libro.getAutor());

        return libroRepository.save(existente);
    }

    public void eliminar(Long id) {
        libroRepository.deleteById(id);
    }
}
