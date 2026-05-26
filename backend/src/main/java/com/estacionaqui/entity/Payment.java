package com.estacionaqui.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity @Table(name = "payments")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Payment {
    @Id @GeneratedValue(strategy = GenerationType.UUID) private UUID id;
    @OneToOne(fetch = FetchType.LAZY) @JoinColumn(name = "reservation_id", nullable = false) private Reservation reservation;
    @Column(nullable = false) private BigDecimal amount;
    @Column(name = "payment_method", nullable = false) private String paymentMethod;
    @Column(nullable = false) private String status = "PENDING";
    private String gatewayTransactionId;
    @Column(length = 1000) private String pixQrCode;
    private LocalDateTime paidAt;
    @Column(updatable = false) private LocalDateTime createdAt;
    @PrePersist protected void onCreate() { createdAt = LocalDateTime.now(); }
}
