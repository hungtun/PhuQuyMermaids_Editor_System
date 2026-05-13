package com.ems.pqmm.domain.entities;

import com.ems.pqmm.domain.enums.PaymentStatus;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "payments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Payment extends BaseEntity {

    @Column(name = "job_id", nullable = false, unique = true)
    private Long jobId;

    @Column(name = "editor_id", nullable = false)
    private Long editorId;

    @Column(name = "base_amount", nullable = false)
    private BigDecimal baseAmount;

    @Column(name = "bonus_percentage", nullable = false)
    private BigDecimal bonusPercentage;

    @Column(name = "final_payout", nullable = false)
    private BigDecimal finalPayout;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentStatus status = PaymentStatus.PENDING;

    @Column(name = "calculated_at", nullable = false, updatable = false)
    private Instant calculatedAt = Instant.now();

    @Column(name = "paid_at")
    private Instant paidAt;
}
