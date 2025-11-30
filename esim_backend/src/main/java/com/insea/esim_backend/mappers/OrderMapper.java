package com.insea.esim_backend.mappers;

import com.insea.esim_backend.DTOs.OrderDTO;
import com.insea.esim_backend.entity.EsimOffer;
import com.insea.esim_backend.entity.Order;
import com.insea.esim_backend.entity.User;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

@Service
public class OrderMapper {
    public OrderDTO toDto(Order order) {
        if (order == null) return null;
        return new OrderDTO(
                order.getId(),
                order.getUser().getId(),     // ↩︎ extraction manuelle
                order.getEsimOffer().getId(),
                order.getQuantity(),
                order.getOrderDate(),
                order.getStatus()
        );
    }

    public Order toEntity(OrderDTO dto, User user, EsimOffer offer) {
        // user et offer sont déjà récupérés par les services (findById)
        if (dto == null) return null;
        Order order = new Order();
        BeanUtils.copyProperties(dto, order, "id", "user", "esimOffer"); // on ignore les refs
        order.setUser(user);
        order.setEsimOffer(offer);
        return order;
    }
}
