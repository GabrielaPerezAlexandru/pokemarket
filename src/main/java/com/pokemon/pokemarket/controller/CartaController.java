package com.pokemon.pokemarket.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.pokemon.pokemarket.model.CartaPokemon;



@Controller
public class CartaController {

    @GetMapping("/cartas") // Si el usuario entra en la ruta "/cartas", Spring ejecutará este método.
    public String cartas(Model model) { // Este método prepara los datos que se mostrarán en la página "cartas.html".

        

        // Creamos una lista vacía que representará el catálogo de cartas de la tienda.
        List<CartaPokemon> catalogo = new ArrayList<>();

        // Creamos un objeto Pikachu utilizando el molde (clase) CartaPokemon.
        CartaPokemon pikachu = new CartaPokemon(
                "Pikachu",
                "Común",
                "Español",
                "Base Set",
                "25/102",
                List.of(

                "/imagenes/pikachu.jpg")
        );
        CartaPokemon charizard = new CartaPokemon(
                "Charizard",
                "Ultra Rara",
                "Español",
                "Base Set",
                "4/102",
                List.of(

                "/imagenes/charizard.jpg")
        );
        CartaPokemon mew = new CartaPokemon(
                "Mew",
                "Rara",
                "Japonés",
                "Southern Islands",
                "9/18",
                List.of(

                "/imagenes/mew.jpg")
        );

        // Añadimos las cartas al catálogo.
        catalogo.add(pikachu);
        catalogo.add(charizard);
        catalogo.add(mew);

        // Enviamos el catálogo al HTML.
        // En la vista podremos acceder a él usando el nombre "listaDeCartas".
        //"Mete la variable catalogo dentro del Model y, cuando llegue al HTML, se llamará listaDeCartas."
        model.addAttribute("listaDeCartas", catalogo);

        // Devuelve la vista "cartas.html".
        return "cartas";
    }
}
