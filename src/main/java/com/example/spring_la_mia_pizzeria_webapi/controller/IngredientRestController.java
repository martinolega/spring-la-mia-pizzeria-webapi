package com.example.spring_la_mia_pizzeria_webapi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.spring_la_mia_pizzeria_webapi.service.IngredientService;
import com.example.spring_la_mia_pizzeria_webapi.model.Ingredient;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.http.ResponseEntity;
import java.util.Optional;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/ingredients")
public class IngredientRestController {

    @Autowired
    private IngredientService ingredientService;

    @GetMapping("")
    public List<Ingredient> index() {
        List<Ingredient> ingredients = ingredientService.findAll();
        return ingredients;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Ingredient> show(@PathVariable Integer id) {
        Optional<Ingredient> ingredientAttempt = ingredientService.findById(id);
        if(ingredientAttempt.isEmpty()) {
            return new ResponseEntity<Ingredient>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<Ingredient>(ingredientAttempt.get(), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Ingredient> update(@PathVariable Integer id, @RequestBody Ingredient ingredient) {
        Optional<Ingredient> ingredientAttempt = ingredientService.findById(id);
        if(ingredientAttempt.isEmpty()) {
            return new ResponseEntity<Ingredient>(HttpStatus.NOT_FOUND);
        }
        ingredient.setId(id);
        return new ResponseEntity<Ingredient>(ingredientService.update(ingredient), HttpStatus.OK);
    }

    @PostMapping("/create")
    public ResponseEntity<Ingredient> create(@RequestBody Ingredient ingredient) {
        return new ResponseEntity<Ingredient>(ingredientService.create(ingredient), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        Optional<Ingredient> ingredientAttempt = ingredientService.findById(id);
        if(ingredientAttempt.isEmpty()) {
            return new ResponseEntity<Void>(HttpStatus.NOT_FOUND);
        }
        ingredientService.deleteById(id);
        return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
    }

}
