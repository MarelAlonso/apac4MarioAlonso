package org.example.apac4_spring.controller;

import org.example.apac4_spring.dto.AlumnoDTO;
import org.example.apac4_spring.service.AlumnoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/api/alumnos")
public class AlumnoController {

    @Autowired
    private AlumnoService alumnoService;


    // GET ALL

    @GetMapping
    public CollectionModel<EntityModel<AlumnoDTO>> findAll() {

        List<EntityModel<AlumnoDTO>> alumnos = alumnoService.findAll()
                .stream()
                .map(dto -> EntityModel.of(dto,
                        linkTo(methodOn(AlumnoController.class).findById(dto.getIdAlumno())).withSelfRel(),
                        linkTo(methodOn(AlumnoController.class).findAll()).withRel("collection")
                ))
                .collect(Collectors.toList());

        return CollectionModel.of(alumnos,
                linkTo(methodOn(AlumnoController.class).findAll()).withSelfRel());
    }


    // GET BY ID

    @GetMapping("/{id}")
    public EntityModel<AlumnoDTO> findById(@PathVariable Long id) {

        AlumnoDTO dto = alumnoService.findById(id);

        return EntityModel.of(dto,
                linkTo(methodOn(AlumnoController.class).findById(id)).withSelfRel(),
                linkTo(methodOn(AlumnoController.class).findAll()).withRel("collection")
        );
    }


    // GET BY NOMBRE

    @GetMapping("/nombre/{nombre}")
    public CollectionModel<EntityModel<AlumnoDTO>> findByNombre(@PathVariable String nombre) {

        List<EntityModel<AlumnoDTO>> alumnos = alumnoService.findByNombre(nombre)
                .stream()
                .map(dto -> EntityModel.of(dto,
                        linkTo(methodOn(AlumnoController.class).findById(dto.getIdAlumno())).withSelfRel()
                ))
                .collect(Collectors.toList());

        return CollectionModel.of(alumnos);
    }


    // CREATE

    @PostMapping
    public EntityModel<AlumnoDTO> create(@RequestBody AlumnoDTO dto) {

        AlumnoDTO created = alumnoService.create(dto);

        return EntityModel.of(created,
                linkTo(methodOn(AlumnoController.class).findById(created.getIdAlumno())).withSelfRel(),
                linkTo(methodOn(AlumnoController.class).findAll()).withRel("collection")
        );
    }


    // PUT

    @PutMapping("/{id}")
    public EntityModel<AlumnoDTO> update(@PathVariable Long id,
                                         @RequestBody AlumnoDTO dto) {

        AlumnoDTO updated = alumnoService.update(id, dto);

        return EntityModel.of(updated,
                linkTo(methodOn(AlumnoController.class).findById(id)).withSelfRel()
        );
    }


    // PATCH

    @PatchMapping("/{id}")
    public EntityModel<AlumnoDTO> patch(@PathVariable Long id,
                                        @RequestBody Map<String, Object> changes) {

        AlumnoDTO updated = alumnoService.partialUpdate(id, changes);

        return EntityModel.of(updated,
                linkTo(methodOn(AlumnoController.class).findById(id)).withSelfRel()
        );
    }


    // DELETE

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        alumnoService.delete(id);
    }



//    // alumnos por curso
    @GetMapping("/curso/{idCurso}")
    public CollectionModel<EntityModel<AlumnoDTO>> findByCurso(
            @PathVariable Long idCurso) {

        List<EntityModel<AlumnoDTO>> alumnos =
                alumnoService.findByCurso(idCurso)
                        .stream()
                        .map(dto -> EntityModel.of(dto,
                                linkTo(methodOn(AlumnoController.class)
                                        .findById(dto.getIdAlumno()))
                                        .withSelfRel()))
                        .toList();

        return CollectionModel.of(alumnos,
                linkTo(methodOn(AlumnoController.class)
                        .findByCurso(idCurso))
                        .withSelfRel());
    }
}