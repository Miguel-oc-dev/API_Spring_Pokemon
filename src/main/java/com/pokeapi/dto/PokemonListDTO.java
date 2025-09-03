package com.pokeapi.dto;

public class PokemonListDTO {
    private Integer pokedexNumber;
    private String name;

    public PokemonListDTO() {}

    public PokemonListDTO(Integer pokedexNumber, String name) {
        this.pokedexNumber = pokedexNumber;
        this.name = name;
    }

    // Getters & Setters
    public Integer getPokedexNumber() {
        return pokedexNumber;
    }

    public void setPokedexNumber(Integer pokedexNumber) {
        this.pokedexNumber = pokedexNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "PokemonListDTO{" +
                "pokedexNumber=" + pokedexNumber +
                ", name='" + name + '\'' +
                '}';
    }
}