package com.pokemon.pokemarket.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.pokemon.pokemarket.model.CartaPokemon;



@Controller
public class CartaController {
    @GetMapping("/cartas")  //si en el buscador esta esta ruta, ejecuta la funcion de debajo
    public String cartas(Model model) {   // El nombre del metodo es "Cartas"

            // Creamos un objeto llamado pikachu a partir del molde CartaPokemon.

            CartaPokemon pikachu = new CartaPokemon(  //la clase CartaPokemon es el molde para nuestro objeto Pikachu,. Con "new CartaPokemon(...)" creamos un objeto nuevo llamado pikachu
                "Pikachu",
                "Común",
                "Español",
                "Base Set",
                "25/102"
            );
            
        // Enviamos el objeto pikachu a la vista.
        // La vista podrá acceder a él usando el nombre "carta".
        model.addAttribute("carta", pikachu);
        
        return "cartas";
    }
    

}
