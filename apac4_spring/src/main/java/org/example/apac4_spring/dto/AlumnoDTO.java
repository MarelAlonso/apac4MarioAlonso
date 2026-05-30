package org.example.apac4_spring.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.apac4_spring.model.Alumno;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AlumnoDTO implements Serializable {

    private static final long serialVersionUID = 137L;

    private Long idAlumno;

    private String nombre;

    private String apellido;

    private String email;

    // solo el id del curso
    private Long cursoId;


    // CONVERSORES


    public static AlumnoDTO fromModel(Alumno alumno) {

        AlumnoDTO dto = new AlumnoDTO();

        dto.setIdAlumno(alumno.getIdAlumno());
        dto.setNombre(alumno.getNombre());
        dto.setApellido(alumno.getApellido());
        dto.setEmail(alumno.getEmail());

        if (alumno.getElcurso() != null) {
            dto.setCursoId(alumno.getElcurso().getIdCurso());
        }

        return dto;
    }

    public static Alumno toModel(AlumnoDTO dto) {

        Alumno alumno = new Alumno();

        alumno.setIdAlumno(dto.getIdAlumno());
        alumno.setNombre(dto.getNombre());
        alumno.setApellido(dto.getApellido());
        alumno.setEmail(dto.getEmail());

        return alumno;
    }
}