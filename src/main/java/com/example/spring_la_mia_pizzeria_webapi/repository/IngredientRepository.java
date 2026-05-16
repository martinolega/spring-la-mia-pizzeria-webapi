package com.example.spring_la_mia_pizzeria_webapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.spring_la_mia_pizzeria_webapi.model.Ingredient;

public interface IngredientRepository extends JpaRepository<Ingredient, Integer>{

}
