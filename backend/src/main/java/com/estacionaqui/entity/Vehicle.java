package com.estacionaqui.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;

@Entity @Table(name = "vehicles")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Vehicle {
    @Id @GeneratedValue(strategy = GenerationType.UUID) private UUID id;
    @Column(nullable = false) private String plate;
    @Column(nullable = false) private String model;
    @Column(nullable = false) private String brand;
    private String color;
    @Column(nullable = false) private String type = "CAR";
    private boolean defaultVehicle = false;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "user_id", nullable = false) private User user;
}
