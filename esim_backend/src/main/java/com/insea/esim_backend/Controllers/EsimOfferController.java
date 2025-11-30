package com.insea.esim_backend.Controllers;

import com.insea.esim_backend.DTOs.EsimOfferDto;
import com.insea.esim_backend.DTOs.UserDTO;
import com.insea.esim_backend.entity.EsimOffer;
import com.insea.esim_backend.service.EsimOfferService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/esim-offers")
@CrossOrigin(origins = "http://localhost:4500", allowCredentials = "true")

public class EsimOfferController {
    private final EsimOfferService esimOfferService;

    @Autowired
    public EsimOfferController(EsimOfferService esimOfferService) {
        this.esimOfferService = esimOfferService;
    }

    @PostMapping
    public EsimOffer createEsimOffer(@RequestBody EsimOffer offer) {
        return esimOfferService.saveEsimOffer(offer);
    }

    @GetMapping
    public List<EsimOffer> getAllOffers() {
        return esimOfferService.getAllEsimOffers();
    }

    @GetMapping("/{id}")
    public EsimOffer getOfferById(@PathVariable Long id) {
        return esimOfferService.getEsimOfferById(id);
    }

    @PutMapping("/{id}")
    public EsimOffer updateOffer(@PathVariable Long id, @RequestBody EsimOffer offer) {
        return esimOfferService.updateEsimOffer(id, offer);
    }

    @DeleteMapping("/{id}")
    public void deleteOffer(@PathVariable Long id) {
        esimOfferService.deleteEsimOffer(id);
    }
    @GetMapping("/by-country")
    public List<EsimOfferDto> getEsimPlansByCountry(@RequestParam String country){
        return esimOfferService.getEsimOfferByCountry(country);
    }
}
