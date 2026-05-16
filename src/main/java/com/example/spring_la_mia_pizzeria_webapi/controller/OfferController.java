package com.example.spring_la_mia_pizzeria_webapi.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.validation.BindingResult;
import org.springframework.ui.Model;
import jakarta.validation.Valid;
import com.example.spring_la_mia_pizzeria_webapi.model.Offer;
import com.example.spring_la_mia_pizzeria_webapi.repository.OfferRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import com.example.spring_la_mia_pizzeria_webapi.service.OfferService;

@Controller
@RequestMapping("/offers")
public class OfferController {

    @Autowired
    private OfferService offerService;

    @PostMapping("/create")
    public String store(@Valid @ModelAttribute("offer") Offer formOffer, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("offer", formOffer);
            return "offers/create-or-edit";
        }
        offerService.create(formOffer);
        return "redirect:/pizzas/" + formOffer.getPizza().getId();
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, Model model) {
        Offer offer = offerService.getById(id);
        model.addAttribute("offer", offer);
        model.addAttribute("edit", true);

        return "offers/create-or-edit";
    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable Integer id, @Valid @ModelAttribute("offer") Offer formOffer, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("offer", formOffer);
            model.addAttribute("edit", true);
            return "offers/create-or-edit";
        }
        offerService.update(formOffer);
        return "redirect:/pizzas/" + formOffer.getPizza().getId();
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        Offer offer = offerService.getById(id);
        Integer pizzaId = offer.getPizza().getId();
        offerService.deleteById(id);
        return "redirect:/pizzas/" + pizzaId;
    }
}
