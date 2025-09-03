# PokéAPI - Spring Boot REST API

## Descripción del Proyecto

API REST para la gestión completa de Pokémon desarrollada con **Spring Boot**. 
La aplicación implementa una arquitectura robusta siguiendo el patrón MVC y permite realizar operaciones CRUD sobre Pokémon y sus movimientos asociados.

---

## 🛠️ Tecnologías Utilizadas

- **Lenguaje:** Java 17
- **Framework:** Spring Boot
- **Base de Datos:** MySQL
- **ORM:** Spring Data JPA 
- **Build Tool:** Gradle
- **Dependencias principales:**
    - Spring Boot Starter Web
    - Spring Boot Starter Data JPA
    - Spring Boot Starter Validation
    - MySQL Connector
    - Lombok
---

## 📁 Estructura del Proyecto

<img width="377" height="748" alt="image" src="https://github.com/user-attachments/assets/86b91a0c-e401-472f-840f-e27049eb2cfa" />

---

## 🚀 Endpoints de la API

### **Base URL:** `http://localhost:8080/api/v1`

| Método | Endpoint | Descripción |
| --- | --- | --- |
| `GET` | `/pokemon` | Lista todos los Pokémon (ID y nombre) |
| `GET` | `/pokemon/{id}` | Obtiene detalles completos de un Pokémon |
| `POST` | `/pokemon` | Crea un nuevo Pokémon |
| `PUT` | `/pokemon/{id}/types` | Actualiza los tipos del Pokémon |
| `PUT` | `/pokemon/{id}/height` | Actualiza la altura del Pokémon |
| `PUT` | `/pokemon/{id}/weight` | Actualiza el peso del Pokémon |
| `POST` | `/pokemon/{id}/moves/{moveId}` | Añade un movimiento al Pokémon |
| `DELETE` | `/pokemon/{id}/moves/{moveId}` | Remueve un movimiento del Pokémon |
| `DELETE` | `/pokemon/{id}` | Elimina un Pokémon |

---

## 📋 Ejemplos de Uso

### 1. **Listar todos los Pokémon**

<img width="1487" height="864" alt="image" src="https://github.com/user-attachments/assets/a130b5c0-01fc-4a67-bd87-f6bd09f74d5c" />


### 2. **Obtener detalles de un Pokémon específico**

<img width="1481" height="595" alt="image" src="https://github.com/user-attachments/assets/09e153db-2a77-4695-a577-ec8bbdae89ee" />


### 3. **Crear un nuevo Pokémon**

<img width="1487" height="563" alt="image" src="https://github.com/user-attachments/assets/7af233f8-3612-40df-9897-3bc96a5e04b5" />


### 4. **Actualizar tipos de un Pokémon**

<img width="1482" height="411" alt="image" src="https://github.com/user-attachments/assets/c13f1e33-b0cd-49c6-8010-92f4cc464d21" />


### 5. **Actualizar altura de un Pokémon**

<img width="1479" height="416" alt="image" src="https://github.com/user-attachments/assets/ada0aeca-4077-4aa7-958c-76eafd7a19b9" />


### 6. **Actualizar peso de un Pokémon**

<img width="1481" height="417" alt="image" src="https://github.com/user-attachments/assets/f9928d32-c69a-44eb-9c4f-0167d47bcf31" />

### 7. **Añadir movimiento a un Pokémon**

<img width="1481" height="360" alt="image" src="https://github.com/user-attachments/assets/14159174-9416-41c9-ba8f-6b4070540552" />

### 8. **Eliminar movimiento por id**

<img width="1482" height="452" alt="image" src="https://github.com/user-attachments/assets/a83e688c-c5e3-4de4-8581-fc32905c2f24" />

### 9. **Eliminar un Pokémon**

<img width="1478" height="380" alt="image" src="https://github.com/user-attachments/assets/f5c1da56-1edb-4664-a801-e0f45903a596" />


## 🏗️ Arquitectura del Proyecto

### **Patrón MVC Implementado**

- **Model:** Entidades JPA (`Pokemon`, `Move`, `MovePokemon`)
```bash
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
```
- **View:** DTOs para las respuestas JSON
```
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
```
  
- **Controller:** Controladores REST que manejan las peticiones HTTP
```
    // GET - Listar todos los Pokémon
    @GetMapping
    public ResponseEntity<List<PokemonListDTO>> getAllPokemon() {
        List<PokemonListDTO> pokemonList = pokemonService.getAllPokemon();
        return ResponseEntity.ok(pokemonList);
    }
```
  
- **Service:** Lógica de negocio y transacciones
```
    @Transactional
    public ApiResponse createPokemon(Pokemon pokemon) {
        try {
            if (pokemon.getName() == null || pokemon.getName().trim().isEmpty()) {
                return new ApiResponse("El nombre del Pokémon es obligatorio", null, false);
            }

            Pokemon saved = pokemonRepo.save(pokemon);
            return new ApiResponse("Pokémon creado correctamente", saved.getPokedexNumber(), true);
        } catch (Exception ex) {
            return new ApiResponse("No se pudo crear el Pokémon: " + ex.getMessage(), null, false);
        }
    }
```

  
- **Repository:** Acceso a datos usando Spring Data JPA
```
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
```

### **Características Técnicas**

- **Arquitectura por capas** Separación de responsabilidades
- **DTOs (Data Transfer Objects)** Optimización de respuestas de la API
- **Manejo de transacciones** Mediante `@Transactional`
- **Validación de datos** con Spring Boot Validation
- **Consultas personalizadas** con `@Query`
- **Relaciones JPA** 
---

## 🗃️ Modelo de Base de Datos

### Tablas Principales:

- **`pokemons`**
- **`moves`**
- **`moves_pokemons`**


## 👨‍💻 Desarrollado por

**Miguel Contreras Ortiz**

- Lenguaje: Java 17
- Framework: Spring Boot 3.2.0
- MVC con Spring Data JPA
