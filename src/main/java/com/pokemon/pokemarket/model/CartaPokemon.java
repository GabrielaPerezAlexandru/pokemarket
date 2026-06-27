package com.pokemon.pokemarket.model;

import java.util.List;

public class CartaPokemon {       //Este es nuestro molde de lo que tiene que llevar la carta pokemon 
    public String nombre;
    public double precio;
    public int stock;
    public String rareza;
    public Integer psa;
    public String idioma;
    public String coleccion;
    public String numeroCarta;
    public List<String> imagenes;
    public String video;
    public String descripcion;


    /*Constructor para crear una carta Pokémon con los datos básicos
    "Cuando alguien quiera crear una carta Pokémon, me tiene que dar un nombre, un precio, un stock y una rareza." */ 
    // Después guarda cada dato en el atributo correspondiente del objeto.

    public CartaPokemon(String nombre, String rareza, String idioma, String coleccion, String numeroCarta, List<String> imagenes) {
        this.nombre = nombre;  //"En el atributo nombre de ESTE objeto que estoy construyendo, guarda el valor del parámetro nombre que acabo de recibir."
        this.rareza = rareza;
        this.idioma = idioma;
        this.coleccion = coleccion;
        this.numeroCarta = numeroCarta;
        this.imagenes= imagenes;
    }



}
