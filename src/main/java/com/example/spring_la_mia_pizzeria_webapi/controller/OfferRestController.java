package com.example.spring_la_mia_pizzeria_webapi.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import com.example.spring_la_mia_pizzeria_webapi.service.OfferService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;
import com.example.spring_la_mia_pizzeria_webapi.model.Offer;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.http.ResponseEntity;
import java.util.Optional;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.DeleteMapping;

@RestController
@RequestMapping("/api/offers")
public class OfferRestController {

    @Autowired
    private OfferService offerService;

    @GetMapping("")
    public List<Offer> index() {
        List<Offer> offers = offerService.findAll();
        return offers;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Offer> show(@PathVariable Integer id) {
        Optional<Offer> offerAttempt = offerService.findById(id);
        if(offerAttempt.isEmpty()) {
            return new ResponseEntity<Offer>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<Offer>(offerAttempt.get(), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Offer> update(@PathVariable Integer id, @RequestBody Offer offer) {
        Optional<Offer> offerAttempt = offerService.findById(id);
        if(offerAttempt.isEmpty()) {
            return new ResponseEntity<Offer>(HttpStatus.NOT_FOUND);
        }
        offer.setId(id);
        return new ResponseEntity<Offer>(offerService.update(offer), HttpStatus.OK);
    }

    @PostMapping("/create")
    public ResponseEntity<Offer> create(@RequestBody Offer offer) {
        return new ResponseEntity<Offer>(offerService.create(offer), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Offer> delete(@PathVariable Integer id) {
        Optional<Offer> offerAttempt = offerService.findById(id);
        if(offerAttempt.isEmpty()) {
            return new ResponseEntity<Offer>(HttpStatus.NOT_FOUND);
        }
        offerService.deleteById(id);
        return new ResponseEntity<Offer>(HttpStatus.NO_CONTENT);
    }
}
