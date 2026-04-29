package com.poketienda.poketienda.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.poketienda.poketienda.model.Pokemon;
import com.poketienda.poketienda.repository.PokemonRepository;


@Service
public class PokemonService {
    @Autowired
    private PokemonRepository pokemonRepository;

    //Obtener todos los usuarios
    public List<Pokemon> getPokemones1() {
        return pokemonRepository.findAll();
    }


    // Guardar un nuevo usuario
    public Pokemon savePokemon(Pokemon pokemon) {
        return pokemonRepository.save(pokemon);
    }

}

