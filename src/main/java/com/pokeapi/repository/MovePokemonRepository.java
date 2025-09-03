package com.pokeapi.repository;

import com.pokeapi.model.MovePokemon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface MovePokemonRepository extends JpaRepository<MovePokemon, Integer> {

    @Modifying
    @Transactional
    @Query("DELETE FROM MovePokemon mp WHERE mp.pokemonId = :pokemonId AND mp.moveId = :moveId")
    void deleteByPokemonIdAndMoveId(@Param("pokemonId") Integer pokemonId, @Param("moveId") Integer moveId);

    @Query("SELECT CASE WHEN COUNT(mp) > 0 THEN true ELSE false END FROM MovePokemon mp WHERE mp.pokemonId = :pokemonId AND mp.moveId = :moveId")
    boolean existsByPokemonIdAndMoveId(@Param("pokemonId") Integer pokemonId, @Param("moveId") Integer moveId);
}