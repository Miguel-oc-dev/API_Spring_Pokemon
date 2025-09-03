package com.pokeapi.repository;

import com.pokeapi.model.Pokemon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PokemonRepository extends JpaRepository<Pokemon, Integer> {

    @Query("SELECT new com.pokeapi.dto.PokemonListDTO(p.pokedexNumber, p.name) FROM Pokemon p ORDER BY p.pokedexNumber")
    List<com.pokeapi.dto.PokemonListDTO> findAllPokemonList();

    @Query("SELECT p FROM Pokemon p LEFT JOIN FETCH p.pokemonMoves pm LEFT JOIN FETCH pm.move WHERE p.pokedexNumber = :pokedexNumber")
    Optional<Pokemon> findByPokedexNumberWithMoves(@Param("pokedexNumber") Integer pokedexNumber);
}