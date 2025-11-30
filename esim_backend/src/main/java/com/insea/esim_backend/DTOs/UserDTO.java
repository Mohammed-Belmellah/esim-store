package com.insea.esim_backend.DTOs;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.insea.esim_backend.entity.Order;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    private Long id;
    private String username;
    private String email;
}
