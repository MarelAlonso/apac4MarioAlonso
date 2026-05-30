package org.example.apac4_spring.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.apac4_spring.dto.AlumnoDTO;
import org.example.apac4_spring.model.Alumno;
import org.example.apac4_spring.model.Curso;
import org.example.apac4_spring.repository.AlumnoRepository;
import org.example.apac4_spring.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
public class AlumnoService {

    @Autowired
    private AlumnoRepository alumnoRepository;
    @Autowired
    private CursoRepository cursoRepository;
    @Autowired
    private ObjectMapper objectMapper;


    // GET ALL
    public List<AlumnoDTO> findAll() {
        return alumnoRepository.findAll()
                .stream()
                .map(AlumnoDTO::fromModel)
                .collect(Collectors.toList());
    }


    // GET BY ID
    public AlumnoDTO findById(Long id) {
        Alumno alumno = alumnoRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Alumno no encontrado"));

        return AlumnoDTO.fromModel(alumno);
    }


    // GET BY NOMBRE
    public List<AlumnoDTO> findByNombre(String nombre) {
        return alumnoRepository.findBynombre(nombre)
                .stream()
                .map(AlumnoDTO::fromModel)
                .collect(Collectors.toList());
    }


    // CREATE
    public AlumnoDTO create(AlumnoDTO dto) {

        Alumno alumno = AlumnoDTO.toModel(dto);

        if (dto.getCursoId() != null) {

            Curso curso = cursoRepository.findById(dto.getCursoId())
                    .orElseThrow(() ->
                            new NoSuchElementException(
                                    "Curso no encontrado con id: "
                                            + dto.getCursoId()));

            alumno.setElcurso(curso);
        }

        Alumno saved = alumnoRepository.save(alumno);

        return AlumnoDTO.fromModel(saved);
    }


    // PUT (UPDATE COMPLETO)

    public AlumnoDTO update(Long id, AlumnoDTO dto) {

        Alumno alumno = alumnoRepository.findById(id)
                .orElseThrow(() ->
                        new NoSuchElementException("Alumno no encontrado"));

        alumno.setNombre(dto.getNombre());
        alumno.setApellido(dto.getApellido());
        alumno.setEmail(dto.getEmail());

        if (dto.getCursoId() != null) {

            Curso curso = cursoRepository.findById(dto.getCursoId())
                    .orElseThrow(() ->
                            new NoSuchElementException(
                                    "Curso no encontrado con id: " + dto.getCursoId()));

            alumno.setElcurso(curso);
        }

        Alumno updated = alumnoRepository.save(alumno);

        return AlumnoDTO.fromModel(updated);
    }


    // PATCH (CORRECTO)

    public AlumnoDTO partialUpdate(Long id, Map<String, Object> changes) {

        Alumno alumno = alumnoRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Alumno no encontrado"));

        Alumno temp = objectMapper.convertValue(changes, Alumno.class);

        if (temp.getNombre() != null) alumno.setNombre(temp.getNombre());
        if (temp.getApellido() != null) alumno.setApellido(temp.getApellido());
        if (temp.getEmail() != null) alumno.setEmail(temp.getEmail());

        return AlumnoDTO.fromModel(alumnoRepository.save(alumno));
    }


    // DELETE

    public void delete(Long id) {

        if (!alumnoRepository.existsById(id)) {
            throw new NoSuchElementException("Alumno no encontrado");
        }

        alumnoRepository.deleteById(id);
    }

    // alumnos por curso
    public List<AlumnoDTO> findByCurso(Long idCurso) {

        return alumnoRepository.findByElcursoIdCurso(idCurso)
                .stream()
                .map(AlumnoDTO::fromModel)
                .toList();
    }


}