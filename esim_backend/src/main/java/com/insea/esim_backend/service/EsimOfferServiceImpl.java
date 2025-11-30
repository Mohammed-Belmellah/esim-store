package com.insea.esim_backend.service;

import com.insea.esim_backend.DTOs.EsimOfferDto;
import com.insea.esim_backend.entity.EsimOffer;
import com.insea.esim_backend.exceptions.RessourceIntrouvableException;
import com.insea.esim_backend.mappers.EsimOfferMapper;
import com.insea.esim_backend.repo.EsimOfferRepo;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class EsimOfferServiceImpl implements EsimOfferService{
    private  EsimOfferRepo esimOfferRepository;
    private EsimOfferMapper mapper;


    @Override
    public EsimOffer saveEsimOffer(EsimOffer offer) {
        return esimOfferRepository.save(offer);
    }

    @Override
    public EsimOffer getEsimOfferById(Long id) {
        return esimOfferRepository.findById(id)
                .orElseThrow(() -> new RessourceIntrouvableException("Offre eSIM introuvable avec l'id: " + id));
    }

    @Override
    public List<EsimOffer> getAllEsimOffers() {
        return esimOfferRepository.findAll();
    }

    @Override
    public EsimOffer updateEsimOffer(Long id, EsimOffer offer) {
        EsimOffer existing = getEsimOfferById(id);

        existing.setDescription(offer.getDescription());

        // Ajouter d'autres champs si nécessaire
        return esimOfferRepository.save(existing);
    }

    @Override
    public void deleteEsimOffer(Long id) {
        esimOfferRepository.deleteById(id);
    }
    @Override
    public List<EsimOfferDto> getEsimOfferByCountry(String country){
        List<EsimOffer> esimOffers= esimOfferRepository.findByCountry(country);
        List<EsimOfferDto> esimOfferDtos= esimOffers.stream().map(esimOffer -> mapper.toDto(esimOffer)).collect(Collectors.toList());
        return esimOfferDtos;
    }
}
