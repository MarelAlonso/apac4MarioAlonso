package org.example.apac4_spring.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;



@RestController
@RequestMapping("/api")
public class IndexController {

    @Value("${spring.application.name}")
    private String appName;

    @Value("${spring.application.dev}")
    private String dev;

    @Value("${spring.application.saludo}")
    private String saludo;

    @Value("${server.port}")
    private String port;

    @GetMapping
    public RepresentationModel<?> index() {

        RepresentationModel<?> model = new RepresentationModel<>();

        model.add(

                // API
                linkTo(methodOn(IndexController.class).index()).withSelfRel(),
                linkTo(methodOn(IndexController.class).info()).withRel("info-servidor"),


                // ALUMNOS

                linkTo(methodOn(AlumnoController.class).findAll())
                        .withRel("todos-los-alumnos"),

                linkTo(methodOn(AlumnoController.class).findByNombre("Alejandro"))
                        .withRel("buscar-alumnos-por-nombre"),

                linkTo(methodOn(AlumnoController.class).findByCurso(1L))
                        .withRel("alumnos-de-un-curso"),


                // CURSOS

                linkTo(methodOn(CursoController.class).findAll())
                        .withRel("todos-los-cursos"),

                linkTo(methodOn(CursoController.class).findBySector("sanidad"))
                        .withRel("buscar-cursos-por-sector")

        );

        return model;
    }

    @GetMapping("/info")
    public Map<String, Object> info() {

        Map<String, Object> datos = new HashMap<>();

        datos.put("aplicacion", appName);
        datos.put("version", "1.0");
        datos.put("puerto", port);
        datos.put("fechaHora", LocalDateTime.now());
        datos.put("saludo", saludo);
        datos.put("desarrollador", dev);
        return datos;
    }
}