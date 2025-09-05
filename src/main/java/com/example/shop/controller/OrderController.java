package com.example.shop.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.shop.repository.OrderRepository;
import com.example.shop.repository.UserRepository;
import com.example.shop.model.OrderEntity;
import com.example.shop.model.User;
import com.example.shop.dto.OrderRequest;
import java.security.Principal;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired 
    private OrderRepository orderRepo;

    @Autowired 
    private UserRepository userRepo;

    @PostMapping("/create")
    public OrderEntity create(@RequestBody OrderRequest req, Principal principal) {
        User u = userRepo.findByUsername(principal.getName()).orElseThrow();
        OrderEntity o = new OrderEntity();
        o.setUser(u);
        o.setItemsJson(req.getItemsJson());
        o.setTotal(req.getTotal());
        return orderRepo.save(o);
    }
}
