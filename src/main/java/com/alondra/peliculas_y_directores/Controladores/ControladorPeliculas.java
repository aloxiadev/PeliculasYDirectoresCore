package com.alondra.peliculas_y_directores.Controladores;

import java.util.HashMap;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/peliculas")
public class ControladorPeliculas {
    private static HashMap<String, String> listaPeliculas = new HashMap<String, String>();

    public ControladorPeliculas() {
        listaPeliculas.put("Winnie the Pooh", "Don Hall");	
        listaPeliculas.put("El zorro y el sabueso", "Ted Berman");
        listaPeliculas.put("Tarzán", "Kevin Lima");		
        listaPeliculas.put("Mulán", "Barry Cook");
        listaPeliculas.put("Oliver", "Kevin Lima");	
        listaPeliculas.put("Big Hero 6", "Don Hall");	
    }

    @GetMapping("")
    public String obtenerTodasLasPeliculas() {
        String peliculas = "";

        //Ciclo que recorre un HushMap
        //keySet() = key es el nombre de la pelicula y y su valor el director
        for(String pelicula : listaPeliculas.keySet()) { //Key
            String director = listaPeliculas.get(pelicula); //Value
            peliculas += "Pelicula: " + pelicula + ", y Director: " + director + "<br>";
        }
        return peliculas;
    }

    //PathVariable para rutas con {...}
    @GetMapping("/{nombre}")
    public String obtenerPeliculaPorNombre(@PathVariable String nombre) {
        for(String pelicula : listaPeliculas.keySet()){
            if(pelicula.equalsIgnoreCase(nombre)){
                String director = listaPeliculas.get(pelicula);
                return "Pelicula: " + pelicula + ", Director:" + director;
            }
        }
        return "La pelicula no se encuentra en nuestra lista.";
    }
    
    @GetMapping("/director/{nombre}")
    public String obtenerPeliculasPorDirector(@PathVariable String nombre) {
        String resultado = "";
        boolean encontrado = false;
        for(String pelicula : listaPeliculas.keySet()){
            String director = listaPeliculas.get(pelicula);

            if(director.equalsIgnoreCase(nombre)){
                resultado += pelicula + "<br>";
                encontrado = true;
            }
        }
        if(!encontrado){
            return "No encontramos peliculas de ese director en nuestra lista";
        }

        return "Peliculas de " + nombre + ": <br>" + resultado;
    }
    

}

