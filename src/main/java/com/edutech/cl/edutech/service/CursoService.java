package com.edutech.cl.edutech.service;

import com.edutech.cl.edutech.model.Curso;
import com.edutech.cl.edutech.repository.CursoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class CursoService {

    @Autowired
    private CursoRepository cursoRepository;

    public List<Curso> findAll() { // Corrección: "findall" → "findAll"
        return cursoRepository.findAll();
    }

    public Curso findById(Integer id) { // Corrección: "FIndById" → "findById"
        return cursoRepository.findById(id).orElse(null); // Mejor práctica para evitar excepción
    }

    public Curso save(Curso curso) {
        return cursoRepository.save(curso);
    }

    public void delete(Integer id) {
        cursoRepository.deleteById(id);
    }
}
