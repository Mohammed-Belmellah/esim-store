package com.insea.esim_backend.DTOs;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.insea.esim_backend.entity.EsimOffer;
import com.insea.esim_backend.entity.Order;
import com.insea.esim_backend.entity.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderDTO {

    private Long id;
    private Long userId;
    private Long esimOfferid;
    private int quantity;
    private LocalDateTime orderDate;
    private Order.Status status;


}