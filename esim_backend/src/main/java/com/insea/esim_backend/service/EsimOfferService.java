package com.insea.esim_backend.service;

import com.insea.esim_backend.DTOs.EsimOfferDto;
import com.insea.esim_backend.entity.EsimOffer;

import java.util.List;

public interface EsimOfferService {
    EsimOffer saveEsimOffer(EsimOffer offer);
    EsimOffer getEsimOfferById(Long id);
    List<EsimOffer> getAllEsimOffers();
    List<EsimOfferDto> getEsimOfferByCountry(String country);
    EsimOffer updateEsimOffer(Long id, EsimOffer offer);
    void deleteEsimOffer(Long id);
}
