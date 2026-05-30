package org.example.apac4_spring.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.apac4_spring.dto.CursoDTO;
import org.example.apac4_spring.model.Curso;
import org.example.apac4_spring.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
public class CursoService {

    @Autowired
    private CursoRepository cursoRepository;

    @Autowired
    private ObjectMapper objectMapper;


    // FIND ALL
    public List<CursoDTO> findAll() {
        return cursoRepository.findAll()
                .stream()
                .map(CursoDTO::fromModel)
                .collect(Collectors.toList());
    }


    // FIND BY ID
    public CursoDTO findById(Long id) {

        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Curso no encontrado"));

        return CursoDTO.fromModel(curso);
    }


    // CREATE
    public CursoDTO create(CursoDTO dto) {

        Curso curso = CursoDTO.toModel(dto);

        Curso saved = cursoRepository.save(curso);

        return CursoDTO.fromModel(saved);
    }


    // UPDATE (PUT)
    public CursoDTO update(Long id, CursoDTO dto) {

        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Curso no encontrado"));

        curso.setNombreCurso(dto.getNombreCurso());
        curso.setSector(dto.getSector());
        curso.setAnyo(dto.getAnyo());

        if (curso.getTutor() != null) {
            curso.getTutor().setNombreTutor(dto.getNombreTutor());
            curso.getTutor().setEmail(dto.getEmailTutor());
        }

        Curso updated = cursoRepository.save(curso);

        return CursoDTO.fromModel(updated);
    }


    // PATCH (PARTIAL UPDATE)

    public CursoDTO partialUpdate(Long id, Map<String, Object> changes) {

        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Curso no encontrado"));

        Curso cursoMapeado = objectMapper.convertValue(changes, Curso.class);

        if (cursoMapeado.getNombreCurso() != null) {
            curso.setNombreCurso(cursoMapeado.getNombreCurso());
        }

        if (cursoMapeado.getSector() != null) {
            curso.setSector(cursoMapeado.getSector());
        }

        if (cursoMapeado.getAnyo() != 0) {
            curso.setAnyo(cursoMapeado.getAnyo());
        }

        if (cursoMapeado.getTutor() != null) {

            if (curso.getTutor() == null) {
                curso.setTutor(new org.example.apac4_spring.model.Tutor());
            }

            if (cursoMapeado.getTutor().getNombreTutor() != null) {
                curso.getTutor().setNombreTutor(cursoMapeado.getTutor().getNombreTutor());
            }

            if (cursoMapeado.getTutor().getEmail() != null) {
                curso.getTutor().setEmail(cursoMapeado.getTutor().getEmail());
            }
        }

        Curso updated = cursoRepository.save(curso);

        return CursoDTO.fromModel(updated);
    }

    // DELETE
    public void delete(Long id) {

        if (!cursoRepository.existsById(id)) {
            throw new NoSuchElementException("Curso no encontrado");
        }

        cursoRepository.deleteById(id);
    }

    //curso por sector
    public List<CursoDTO> findBySector(String sector) {

        return cursoRepository.findBySectorIgnoreCase(sector)
                .stream()
                .map(CursoDTO::fromModel)
                .toList();
    }

}