package com.example.demo;

import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/peliculas")
public class PeliculaController {

    private final List<Pelicula> peliculas = Arrays.asList(

        new Pelicula(
            1,
            "Interstellar",
            2014,
            "Christopher Nolan",
            "Ciencia ficción",
            "Un grupo de astronautas viaja por el espacio buscando un nuevo hogar para la humanidad."
        ),

        new Pelicula(
            2,
            "Shrek",
            2001,
            "Andrew Adamson",
            "Animación",
            "Un ogro comienza una aventura para rescatar a una princesa."
        ),

        new Pelicula(
            3,
            "Titanic",
            1997,
            "James Cameron",
            "Drama",
            "Dos jóvenes se conocen durante el viaje inaugural del Titanic."
        ),

        new Pelicula(
            4,
            "Spider-Man",
            2002,
            "Sam Raimi",
            "Acción",
            "Peter Parker obtiene poderes especiales después de ser mordido por una araña."
        ),

        new Pelicula(
            5,
            "Coco",
            2017,
            "Lee Unkrich",
            "Animación",
            "Miguel viaja al mundo de los muertos para descubrir la historia de su familia."
        )
    );

    @GetMapping
    public List<Pelicula> obtenerPeliculas() {
        return peliculas;
    }

    @GetMapping("/{id}")
    public Pelicula obtenerPeliculaPorId(@PathVariable int id) {

        return peliculas.stream()
                .filter(pelicula -> pelicula.getId() == id)
                .findFirst()
                .orElse(null);
    }
}