package com.pokeapi.dto;

import java.util.List;
import java.util.ArrayList;

public class PokemonDetailDTO {
    private Integer pokedexNumber;
    private String name;
    private List<String> types;
    private Double height;
    private Double weight;
    private String description;
    private List<String> moves;

    public PokemonDetailDTO() {
        this.types = new ArrayList<>();
        this.moves = new ArrayList<>();
    }

    public PokemonDetailDTO(Integer pokedexNumber, String name, List<String> types,
                            Double height, Double weight, String description, List<String> moves) {
        this.pokedexNumber = pokedexNumber;
        this.name = name;
        this.types = types != null ? types : new ArrayList<>();
        this.height = height;
        this.weight = weight;
        this.description = description;
        this.moves = moves != null ? moves : new ArrayList<>();
    }

    // Getters y Setters
    public Integer getPokedexNumber() { return pokedexNumber; }

    public void setPokedexNumber(Integer pokedexNumber) {
        this.pokedexNumber = pokedexNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<String> getTypes() { return types; }

    public void setTypes(List<String> types) {
        this.types = types != null ? types : new ArrayList<>();
    }

    public Double getHeight() {
        return height;
    }

    public void setHeight(Double height) {
        this.height = height;
    }

    public Double getWeight() {
        return weight;
    }

    public void setWeight(Double weight) {
        this.weight = weight;
    }

    public String getDescription() { return description; }

    public void setDescription(String description) { this.description = description; }

    public List<String> getMoves() {
        return moves;
    }

    public void setMoves(List<String> moves) {
        this.moves = moves != null ? moves : new ArrayList<>();
    }

    @Override
    public String toString() {
        return "PokemonDetailDTO{" +
                "pokedexNumber=" + pokedexNumber +
                ", name='" + name + '\'' +
                ", types=" + types +
                ", height=" + height +
                ", weight=" + weight +
                ", movesCount=" + (moves != null ? moves.size() : 0) +
                '}';
    }
}