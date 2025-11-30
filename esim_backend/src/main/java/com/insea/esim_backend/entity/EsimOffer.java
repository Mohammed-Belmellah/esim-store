package com.insea.esim_backend.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "esim_offers")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EsimOffer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private String dataAmount; // ex: "5GB"
    private int validityDays;  // ex: 30
    private double price;
    private String country;
    private String codeQR;
    private String operator;


    @OneToMany(mappedBy = "esimOffer", cascade = CascadeType.ALL)
    @JsonManagedReference(value = "offer-order")
    private List<Order> orders;
}
