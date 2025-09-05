package com.example.shop.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;
import java.util.List;

@Entity
@Getter @Setter @NoArgsConstructor
@Table(name="orders")
public class OrderEntity {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Instant createdAt = Instant.now();

  @ManyToOne
  private User user;

  @Lob
  private String itemsJson; // simple: store item list or build a proper OrderItem entity

  private double total;
}
