package com.insea.esim_backend.mappers;

import com.insea.esim_backend.DTOs.EsimOfferDto;
import com.insea.esim_backend.entity.EsimOffer;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

@Service
public class EsimOfferMapper {
    public EsimOfferDto toDto(EsimOffer offer) {
        if (offer == null) return null;
        EsimOfferDto dto = new EsimOfferDto();
        BeanUtils.copyProperties(offer, dto);
        return dto;
    }

    public EsimOffer toEntity(EsimOfferDto dto) {
        if (dto == null) return null;
        EsimOffer offer = new EsimOffer();
        BeanUtils.copyProperties(dto, offer, "id"); // id auto‑généré
        return offer;
    }
}
