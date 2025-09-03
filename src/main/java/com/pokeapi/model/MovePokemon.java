package com.pokeapi.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "moves_pokemons")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MovePokemon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "move_id")
    private Integer moveId;

    @Column(name = "pokemon_id")
    private Integer pokemonId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "move_id", insertable = false, updatable = false)
    private Move move;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pokemon_id", insertable = false, updatable = false)
    private Pokemon pokemon;
}