package org.example.apac4_spring.controller;

import org.example.apac4_spring.dto.CursoDTO;
import org.example.apac4_spring.service.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/api/cursos")
public class CursoController {

    @Autowired
    private CursoService cursoService;


    // GET ALL

    @GetMapping
    public CollectionModel<EntityModel<CursoDTO>> findAll() {

        List<EntityModel<CursoDTO>> cursos = cursoService.findAll()
                .stream()
                .map(dto -> EntityModel.of(dto,
                        linkTo(methodOn(CursoController.class).findById(dto.getIdCurso())).withSelfRel(),
                        linkTo(methodOn(CursoController.class).findAll()).withRel("collection")
                ))
                .collect(Collectors.toList());

        return CollectionModel.of(cursos,
                linkTo(methodOn(CursoController.class).findAll()).withSelfRel());
    }


    // GET BY ID

    @GetMapping("/{id}")
    public EntityModel<CursoDTO> findById(@PathVariable Long id) {

        CursoDTO dto = cursoService.findById(id);

        return EntityModel.of(dto,
                linkTo(methodOn(CursoController.class).findById(id)).withSelfRel(),
                linkTo(methodOn(CursoController.class).findAll()).withRel("collection")
        );
    }


    // CREATE

    @PostMapping
    public EntityModel<CursoDTO> create(@RequestBody CursoDTO dto) {

        CursoDTO created = cursoService.create(dto);

        return EntityModel.of(created,
                linkTo(methodOn(CursoController.class).findById(created.getIdCurso())).withSelfRel(),
                linkTo(methodOn(CursoController.class).findAll()).withRel("collection")
        );
    }


    // PUT

    @PutMapping("/{id}")
    public EntityModel<CursoDTO> update(@PathVariable Long id,
                                        @RequestBody CursoDTO dto) {

        CursoDTO updated = cursoService.update(id, dto);

        return EntityModel.of(updated,
                linkTo(methodOn(CursoController.class).findById(id)).withSelfRel()
        );
    }


    // PATCH

    @PatchMapping("/{id}")
    public EntityModel<CursoDTO> patch(@PathVariable Long id,
                                       @RequestBody Map<String, Object> changes) {

        CursoDTO updated = cursoService.partialUpdate(id, changes);

        return EntityModel.of(updated,
                linkTo(methodOn(CursoController.class).findById(id)).withSelfRel()
        );
    }


    // DELETE

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        cursoService.delete(id);
    }

    // curso por sector
    @GetMapping("/sector/{sector}")
    public CollectionModel<EntityModel<CursoDTO>> findBySector(
            @PathVariable String sector) {

        List<EntityModel<CursoDTO>> cursos =
                cursoService.findBySector(sector)
                        .stream()
                        .map(dto -> EntityModel.of(dto,
                                linkTo(methodOn(CursoController.class)
                                        .findById(dto.getIdCurso()))
                                        .withSelfRel()))
                        .toList();

        return CollectionModel.of(cursos,
                linkTo(methodOn(CursoController.class)
                        .findBySector(sector))
                        .withSelfRel());
    }
}