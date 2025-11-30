package com.insea.esim_backend.DTOs;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EsimOfferDto {
    private Long id;
    private String description;
    private String dataAmount; // ex: "5GB"
    private int validityDays;  // ex: 30
    private double price;
    private String country;
    private String codeQR;
    private String operator;
}
