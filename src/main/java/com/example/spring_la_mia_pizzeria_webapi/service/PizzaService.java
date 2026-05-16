package com.example.spring_la_mia_pizzeria_webapi.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;

import com.example.spring_la_mia_pizzeria_webapi.repository.IngredientRepository;
import com.example.spring_la_mia_pizzeria_webapi.repository.OfferRepository;
import com.example.spring_la_mia_pizzeria_webapi.repository.PizzaRepository;
import com.example.spring_la_mia_pizzeria_webapi.model.Pizza;

import com.example.spring_la_mia_pizzeria_webapi.model.Offer;

import java.util.List;

import java.util.Optional;


@Service
public class PizzaService {

    @Autowired
    private PizzaRepository pizzaRepository;
    
    @Autowired
    private OfferRepository offerRepository;

    public List<Pizza> findAll() {
        return pizzaRepository.findAll();
    }

    public List<Pizza> findByNameContainingIgnoreCase(String keyword) {
        return pizzaRepository.findByNameContainingIgnoreCase(keyword);
    }

    public List<Pizza> findAllSortedByName() {
        return pizzaRepository.findAll(Sort.by("name"));
    }

    public Optional<Pizza> findById(Integer id) {
        return pizzaRepository.findById(id);
    }

    public Pizza getById(Integer id) {
        Optional<Pizza> optionalPizza = pizzaRepository.findById(id);
        if(optionalPizza.isEmpty()) {
            //Lanciamo una not found
        }
        return optionalPizza.get();
    }

    public Pizza create(Pizza pizza) {
        return pizzaRepository.save(pizza);
    }

    public Pizza update(Pizza pizza) {
        return pizzaRepository.save(pizza);
    }

    public void delete(Pizza pizza) {
        for(Offer offerToDelete : pizza.getOffers()) {
            offerRepository.delete(offerToDelete);
        }
        pizzaRepository.delete(pizza);
    }

    public void deleteById(Integer id) {
        Pizza pizza = pizzaRepository.findById(id).get();
        delete(pizza);
    }

    public Boolean exists(Pizza pizza) {
        return pizzaRepository.existsById(pizza.getId());
    }

    public Boolean existsById(Integer id) {
        return pizzaRepository.existsById(id);
    }
}
