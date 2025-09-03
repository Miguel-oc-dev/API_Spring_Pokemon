package com.pokeapi.controller;

import com.pokeapi.dto.ApiResponse;
import com.pokeapi.dto.PokemonDetailDTO;
import com.pokeapi.dto.PokemonListDTO;
import com.pokeapi.model.Pokemon;
import com.pokeapi.service.PokemonService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/pokemon")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")

public class PokemonController {
    private final PokemonService pokemonService;

    // GET - Listar todos los Pokémon
    @GetMapping
    public ResponseEntity<List<PokemonListDTO>> getAllPokemon() {
        List<PokemonListDTO> pokemonList = pokemonService.getAllPokemon();
        return ResponseEntity.ok(pokemonList);
    }

    // GET - Consultar Pokémon por número
    @GetMapping("/{pokedexNumber}")
    public ResponseEntity<PokemonDetailDTO> getPokemonByNumber(@PathVariable Integer pokedexNumber) {
        Optional<PokemonDetailDTO> pokemon = pokemonService.getPokemonByNumber(pokedexNumber);
        return pokemon.map(ResponseEntity::ok)
                .orElse(ResponseEntity
                        .notFound()
                        .build());
//        if (pokemon.isPresent()) {
//            return ResponseEntity.ok(pokemon.get());
//        } else {
//            return ResponseEntity.notFound().build();
//        }
    }

    // POST - Crear nuevo Pokémon
    @PostMapping
    public ResponseEntity<ApiResponse> createPokemon(@RequestBody Pokemon newPokemon) {
        ApiResponse result = pokemonService.createPokemon(newPokemon);

        if (result.isSuccess()) {
            return ResponseEntity.ok(result);
        } else {
            return ResponseEntity.badRequest().body(result);
        }
    }

    // PUT - Actualizar tipos del Pokémon
    @PutMapping("/{pokedexNumber}/types")
    public ResponseEntity<ApiResponse> updatePokemonTypes(
            @PathVariable Integer pokedexNumber,
            @RequestParam String type1,
            @RequestParam(required = false) String type2) {
        ApiResponse response = pokemonService.updatePokemonTypes(pokedexNumber, type1, type2);
        if (response.isSuccess()) {
            return ResponseEntity.ok(response);
        }
        return ResponseEntity.badRequest().body(response);
    }

    // PUT - Actualizar altura del Pokémon
    @PutMapping("/{pokedexNumber}/height")
    public ResponseEntity<ApiResponse> updatePokemonHeight(
            @PathVariable Integer pokedexNumber,
            @RequestParam Double height) {
        ApiResponse response = pokemonService.updatePokemonHeight(pokedexNumber, height);

        if (response.isSuccess()) {
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    // PUT - Actualizar peso del Pokémon
    @PutMapping("/{pokedexNumber}/weight")
    public ResponseEntity<ApiResponse> updatePokemonWeight(
            @PathVariable Integer pokedexNumber,
            @RequestParam Double weight) {
        ApiResponse response = pokemonService.updatePokemonWeight(pokedexNumber, weight);
        if (response.isSuccess()) {
            return ResponseEntity.ok(response);
        }
        return ResponseEntity.badRequest().body(response);
    }

    // POST - Añadir movimiento al Pokémon
    @PostMapping("/{pokedexNumber}/moves/{moveId}")
    public ResponseEntity<ApiResponse> addMoveToPokemon(
            @PathVariable Integer pokedexNumber,
            @PathVariable Integer moveId) {
        ApiResponse response = pokemonService.addMoveToPokemon(pokedexNumber, moveId);
        if (response.isSuccess()) {
            return ResponseEntity.ok(response);
        }
        return ResponseEntity.badRequest().body(response);
    }

    // DELETE - Remover movimiento del Pokémon
    @DeleteMapping("/{pokedexNumber}/moves/{moveId}")
    public ResponseEntity<ApiResponse> removeMoveFromPokemon(
            @PathVariable Integer pokedexNumber,
            @PathVariable Integer moveId) {
        ApiResponse response = pokemonService.removeMoveFromPokemon(pokedexNumber, moveId);
        if (response.isSuccess()) {
            return ResponseEntity.ok(response);
        }
        return ResponseEntity.badRequest().body(response);
    }

    // DELETE - Eliminar Pokémon
    @DeleteMapping("/{pokedexNumber}")
    public ResponseEntity<ApiResponse> deletePokemon(@PathVariable Integer pokedexNumber) {
        ApiResponse response = pokemonService.deletePokemon(pokedexNumber);
        if (response.isSuccess()) {
            return ResponseEntity.ok(response);
        }
        return ResponseEntity.badRequest().body(response);
    }
}