package com.pokeapi.dto;

public class ApiResponse {
    private String message;
    private Integer pokemonId;
    private boolean success;

    // Constructor vacío
    public ApiResponse() {}

    public ApiResponse(String message, Integer pokemonId, boolean success) {
        this.message = message;
        this.pokemonId = pokemonId;
        this.success = success;
    }

    public static ApiResponse success(String message, Integer pokemonId) {
        return new ApiResponse(message, pokemonId, true);
    }

    public static ApiResponse error(String message) {
        return new ApiResponse(message, null, false);
    }

    // Getters & Setters
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Integer getPokemonId() { return pokemonId; }

    public void setPokemonId(Integer pokemonId) { this.pokemonId = pokemonId; }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public boolean getSuccess() {
        return success;
    }

    @Override
    public String toString() {
        return "ApiResponse{" +
                "message='" + message + '\'' +
                ", pokemonId=" + pokemonId +
                ", success=" + success +
                '}';
    }
}