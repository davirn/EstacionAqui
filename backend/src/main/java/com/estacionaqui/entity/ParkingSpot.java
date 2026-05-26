package com.estacionaqui.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;

@Entity @Table(name = "parking_spots")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ParkingSpot {
    @Id @GeneratedValue(strategy = GenerationType.UUID) private UUID id;
    @Column(nullable = false) private String code;
    @Column(nullable = false) private String type = "STANDARD";
    @Column(nullable = false) private String status = "AVAILABLE";
    private Integer floorLevel = 0;
    private boolean covered;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parking_lot_id", nullable = false) private ParkingLot parkingLot;
}
