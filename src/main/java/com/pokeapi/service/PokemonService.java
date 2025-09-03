package com.pokeapi.service;

import com.pokeapi.dto.ApiResponse;
import com.pokeapi.dto.PokemonDetailDTO;
import com.pokeapi.dto.PokemonListDTO;
import com.pokeapi.model.Move;
import com.pokeapi.model.MovePokemon;
import com.pokeapi.model.Pokemon;
import com.pokeapi.repository.MoveRepository;
import com.pokeapi.repository.MovePokemonRepository;
import com.pokeapi.repository.PokemonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class PokemonService {

    @Autowired
    private PokemonRepository pokemonRepo;

    @Autowired
    private MoveRepository moveRepo;

    @Autowired
    private MovePokemonRepository movePokemonRepo;

    public List<PokemonListDTO> getAllPokemon() {
        return pokemonRepo.findAllPokemonList();
    }

    public Optional<PokemonDetailDTO> getPokemonByNumber(Integer pokedexNumber) {
        Optional<Pokemon> pokemon = pokemonRepo.findByPokedexNumberWithMoves(pokedexNumber);

        if (!pokemon.isPresent()) {
            return Optional.empty();
        }

        Pokemon poke = pokemon.get();
        List<String> movesList = poke.getPokemonMoves()
                .stream()
                .map(movePokemon -> movePokemon.getMove().getName())
                .toList();

        PokemonDetailDTO result = new PokemonDetailDTO();
        result.setPokedexNumber(poke.getPokedexNumber());
        result.setName(poke.getName());
        result.setTypes(poke.getTypes());
        result.setHeight(poke.getHeight());
        result.setWeight(poke.getWeight());
        result.setDescription(poke.getDescription());
        result.setMoves(movesList);

        return Optional.of(result);
    }

    @Transactional
    public ApiResponse createPokemon(Pokemon pokemon) {
        try {
            // Validación básica antes de guardar
            if (pokemon.getName() == null || pokemon.getName().trim().isEmpty()) {
                return new ApiResponse("El nombre del Pokémon es obligatorio", null, false);
            }

            Pokemon saved = pokemonRepo.save(pokemon);
            return new ApiResponse("Pokémon creado correctamente", saved.getPokedexNumber(), true);
        } catch (Exception ex) {
            return new ApiResponse("No se pudo crear el Pokémon: " + ex.getMessage(), null, false);
        }
    }

    @Transactional
    public ApiResponse updatePokemonTypes(Integer pokedexNumber, String type1, String type2) {
        Pokemon pokemon = pokemonRepo.findById(pokedexNumber).orElse(null);
        if (pokemon == null) {
            return new ApiResponse("No existe un Pokémon con ese número", null, false);
        }

        pokemon.setType1(type1);
        pokemon.setType2(type2);
        pokemonRepo.save(pokemon);

        return new ApiResponse("Tipos actualizados exitosamente", pokedexNumber, true);
    }

    @Transactional
    public ApiResponse updatePokemonHeight(Integer pokedexNumber, Double height) {
        Optional<Pokemon> pokemonOpt = pokemonRepo.findById(pokedexNumber);
        if (pokemonOpt.isEmpty()) {
            return new ApiResponse("Pokémon no encontrado", null, false);
        }

        Pokemon poke = pokemonOpt.get();
        poke.setHeight(height);
        pokemonRepo.save(poke);

        return new ApiResponse("Altura actualizada", pokedexNumber, true);
    }

    @Transactional
    public ApiResponse updatePokemonWeight(Integer pokedexNumber, Double weight) {
        var pokemonOpt = pokemonRepo.findById(pokedexNumber);
        if (pokemonOpt.isEmpty()) {
            return new ApiResponse("Pokémon inexistente", null, false);
        }

        var poke = pokemonOpt.get();
        poke.setWeight(weight);
        pokemonRepo.save(poke);

        return new ApiResponse("Peso del Pokémon modificado", pokedexNumber, true);
    }

    @Transactional
    public ApiResponse addMoveToPokemon(Integer pokedexNumber, Integer moveId) {
        // Verificar que el pokemon existe
        if (!pokemonRepo.existsById(pokedexNumber)) {
            return new ApiResponse("El Pokémon no existe", null, false);
        }

        // Verificar que el movimiento existe
        boolean moveExists = moveRepo.existsById(moveId);
        if (!moveExists) {
            return new ApiResponse("Ese movimiento no existe en la base de datos", null, false);
        }

        // Verificar si ya tiene el movimiento
        boolean alreadyHasMove = movePokemonRepo.existsByPokemonIdAndMoveId(pokedexNumber, moveId);
        if (alreadyHasMove) {
            return new ApiResponse("Este Pokémon ya conoce ese movimiento", null, false);
        }

        MovePokemon relation = new MovePokemon();
        relation.setPokemonId(pokedexNumber);
        relation.setMoveId(moveId);
        movePokemonRepo.save(relation);

        return new ApiResponse("Movimiento aprendido correctamente", pokedexNumber, true);
    }

    @Transactional
    public ApiResponse removeMoveFromPokemon(Integer pokedexNumber, Integer moveId) {
        boolean hasMove = movePokemonRepo.existsByPokemonIdAndMoveId(pokedexNumber, moveId);
        if (!hasMove) {
            return new ApiResponse("El Pokémon no conoce ese movimiento", null, false);
        }

        movePokemonRepo.deleteByPokemonIdAndMoveId(pokedexNumber, moveId);
        return new ApiResponse("Movimiento olvidado", pokedexNumber, true);
    }

    @Transactional
    public ApiResponse deletePokemon(Integer pokedexNumber) {
        boolean exists = pokemonRepo.existsById(pokedexNumber);
        if (!exists) {
            return new ApiResponse("No se puede eliminar un Pokémon que no existe", null, false);
        }

        pokemonRepo.deleteById(pokedexNumber);
        return new ApiResponse("Pokémon eliminado de la Pokédex", pokedexNumber, true);
    }
}