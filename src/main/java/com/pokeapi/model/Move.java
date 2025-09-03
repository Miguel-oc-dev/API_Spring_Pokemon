package com.pokeapi.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.List;

@Entity
@Table(name = "moves")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Move {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "type", length = 50)
    private String type;

    @Column(name = "power")
    private Integer power;

    @Column(name = "accuracy")
    private Integer accuracy;

    @OneToMany(mappedBy = "move", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<MovePokemon> movePokemon;
}