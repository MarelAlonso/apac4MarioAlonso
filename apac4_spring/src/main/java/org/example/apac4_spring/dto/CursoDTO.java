package org.example.apac4_spring.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.apac4_spring.model.Curso;
import org.example.apac4_spring.model.Tutor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CursoDTO implements Serializable {

    private static final long serialVersionUID = 137L;

    private Long idCurso;

    private String nombreCurso;

    private String sector;

    private Integer anyo;

    private String nombreTutor;

    private String emailTutor;


    private Integer numeroAlumnos;


    // CONVERSORES


    public static CursoDTO fromModel(Curso curso) {

        CursoDTO dto = new CursoDTO();

        dto.setIdCurso(curso.getIdCurso());
        dto.setNombreCurso(curso.getNombreCurso());
        dto.setSector(curso.getSector());
        dto.setAnyo(curso.getAnyo());

        if (curso.getTutor() != null) {
            dto.setNombreTutor(curso.getTutor().getNombreTutor());
            dto.setEmailTutor(curso.getTutor().getEmail());
        }

        dto.setNumeroAlumnos(
                curso.getAlumnos() != null
                        ? curso.getAlumnos().size()
                        : 0
        );

        return dto;
    }

    public static Curso toModel(CursoDTO dto) {

        Curso curso = new Curso();

        curso.setIdCurso(dto.getIdCurso());
        curso.setNombreCurso(dto.getNombreCurso());
        curso.setSector(dto.getSector());
        curso.setAnyo(dto.getAnyo());

        Tutor tutor = new Tutor();
        tutor.setNombreTutor(dto.getNombreTutor());
        tutor.setEmail(dto.getEmailTutor());

        curso.setTutor(tutor);

        return curso;
    }
}