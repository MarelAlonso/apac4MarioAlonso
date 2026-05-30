package org.example.apac4_spring.repository;

import jakarta.transaction.Transactional;
import org.example.apac4_spring.model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
@Transactional
public interface CursoRepository extends JpaRepository<Curso, Long> {

    List<Curso> findBySectorIgnoreCase(String sector);
}
