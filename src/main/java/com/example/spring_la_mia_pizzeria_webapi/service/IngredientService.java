package com.example.spring_la_mia_pizzeria_webapi.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.spring_la_mia_pizzeria_webapi.repository.IngredientRepository;
import com.example.spring_la_mia_pizzeria_webapi.model.Ingredient;

import java.lang.classfile.ClassFile.Option;
import java.util.List;
import java.util.Optional;
import com.example.spring_la_mia_pizzeria_webapi.repository.PizzaRepository;
import com.example.spring_la_mia_pizzeria_webapi.model.Pizza;

@Service
public class IngredientService {

    @Autowired
    private IngredientRepository ingredientRepository;

    @Autowired
    private PizzaRepository pizzaRepository;

    public List<Ingredient> findAll() {
        return ingredientRepository.findAll();
    }

    public Ingredient getById(Integer id) {
        return ingredientRepository.findById(id).get();
    }

    public Optional<Ingredient> findById(Integer id) {
        return ingredientRepository.findById(id);
    }

    public Ingredient create(Ingredient ingredient) {
        return ingredientRepository.save(ingredient);
    }

    public Ingredient update(Ingredient ingredient) {
        return ingredientRepository.save(ingredient);
    }

    public void delete(Ingredient ingredient) {
        for(Pizza pizza : ingredient.getPizzas()) {
            pizza.getIngredients().remove(ingredient);
            pizzaRepository.save(pizza);
        }
        ingredientRepository.delete(ingredient);
    }

    public void deleteById(Integer id) {
        Ingredient ingredient = ingredientRepository.findById(id).get();
        delete(ingredient);
    }

    public Boolean exists(Ingredient ingredient) {
        return ingredientRepository.existsById(ingredient.getId());
    }

    public Boolean existsById(Integer id) {
        return ingredientRepository.existsById(id);
    }
}
