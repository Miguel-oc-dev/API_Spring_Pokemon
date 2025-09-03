package com.pokeapi.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.List;

@Entity
@Table(name = "pokemons")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pokemon {

    @Id
    @Column(name = "id")
    private Integer pokedexNumber;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "type_1", length = 50)
    private String type1;

    @Column(name = "type_2", length = 50)
    private String type2;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "weight")
    private Double weight;

    @Column(name = "height")
    private Double height;

    @Column(name = "mega_evolves")
    private Boolean megaEvolves;

    @Column(name = "evolves")
    private String evolves;

    @OneToMany(mappedBy = "pokemon", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<MovePokemon> pokemonMoves;

    // Método auxiliar para obtener tipos como lista
    public List<String> getTypes() {
        if (type2 != null && !type2.trim().isEmpty()) {
            return List.of(type1, type2);
        }
        return List.of(type1);
    }
}