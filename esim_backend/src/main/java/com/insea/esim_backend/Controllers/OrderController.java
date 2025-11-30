package com.insea.esim_backend.Controllers;

import com.insea.esim_backend.DTOs.OrderDTO;
import com.insea.esim_backend.entity.EsimOffer;
import com.insea.esim_backend.entity.Order;
import com.insea.esim_backend.entity.User;
import com.insea.esim_backend.exceptions.RessourceIntrouvableException;
import com.insea.esim_backend.mappers.OrderMapper;
import com.insea.esim_backend.service.EsimOfferService;
import com.insea.esim_backend.service.OrderService;
import com.insea.esim_backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.jaxb.SpringDataJaxb;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
@CrossOrigin(
        origins = "http://localhost:4500",
        allowCredentials = "true"
)

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private  OrderService orderService;
    private UserService userService;
    private EsimOfferService esimOfferService;
    private OrderMapper orderMapper;

    @Autowired
    public OrderController(OrderService orderService,UserService userService,EsimOfferService esimOfferService,OrderMapper orderMapper) {
        this.userService=userService;
        this.orderService = orderService;
        this.esimOfferService=esimOfferService;
        this.orderMapper=orderMapper;
    }

    @PostMapping
    public ResponseEntity<OrderDTO> createOrder(
            @RequestBody OrderDTO orderDto,
            @AuthenticationPrincipal OAuth2User oauthUser) {

        System.out.println("==== createOrder called ====");
        System.out.println("OAuth2User: " + oauthUser);

        if (oauthUser == null) throw new RuntimeException("User not authenticated!");
        String email = oauthUser.getAttribute("email");
        User user;

        try {
            user = userService.getUserByEmail(email);
        } catch (RessourceIntrouvableException e) {

            user = new User();
            user.setEmail(email);
            user.setUsername(oauthUser.getAttribute("name"));
            user.setRole("User");
            user.setProvider("google");

            userService.saveUser(user);
        }

        Order order = new Order();
        order.setUser(user);
        order.setQuantity(orderDto.getQuantity());
        order.setOrderDate(LocalDateTime.now());
        order.setStatus(Order.Status.PENDING);

        EsimOffer offer = esimOfferService.getEsimOfferById(orderDto.getEsimOfferid());
        order.setEsimOffer(offer);

        orderService.saveOrder(order);

        OrderDTO responseDto = orderMapper.toDto(order);

        return ResponseEntity.ok(responseDto);
    }


    @GetMapping
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping("/{id}")
    public Order getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }

    @PutMapping("/{id}")
    public Order updateOrder(@PathVariable Long id, @RequestBody Order order) {
        return orderService.updateOrder(id, order);
    }

    @DeleteMapping("/{id}")
    public void deleteOrder(@PathVariable Long id) {
        orderService.deleteOrder(id);
    }
}
