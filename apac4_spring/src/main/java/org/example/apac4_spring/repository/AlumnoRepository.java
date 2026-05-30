package org.example.apac4_spring.repository;

import jakarta.transaction.Transactional;
import org.example.apac4_spring.model.Alumno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Transactional
public interface AlumnoRepository extends JpaRepository<Alumno, Long> {


    List<Alumno> findBynombre(String nombre);

    List<Alumno> findByElcursoIdCurso(Long idCurso);
}
