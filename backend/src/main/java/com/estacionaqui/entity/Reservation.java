package com.estacionaqui.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity @Table(name = "reservations")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Reservation {
    @Id @GeneratedValue(strategy = GenerationType.UUID) private UUID id;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "user_id", nullable = false) private User user;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "spot_id", nullable = false) private ParkingSpot spot;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "vehicle_id") private Vehicle vehicle;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private LocalDateTime checkinTime;
    private LocalDateTime checkoutTime;
    private BigDecimal estimatedPrice;
    private BigDecimal finalPrice;
    @Column(nullable = false) private String status = "PENDING";
    @Column(unique = true) private String qrCode;
    private String cancellationReason;
    @OneToOne(mappedBy = "reservation", cascade = CascadeType.ALL) private Payment payment;
    @Column(updatable = false) private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    @PrePersist protected void onCreate() { createdAt = updatedAt = LocalDateTime.now(); }
    @PreUpdate protected void onUpdate() { updatedAt = LocalDateTime.now(); }
}
