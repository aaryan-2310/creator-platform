package com.example.creatorplatform.domain;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "payouts")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Payout implements Serializable {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  @Column(name = "id", updatable = false, nullable = false)
  private java.util.UUID id;

  // <SPEC_FORGE:ENTITY:Payout:GENERATED:V1:START>
  @Column(name = "amount", nullable = false)
  private BigDecimal amount;

  @Column(name = "payout_date", nullable = false)
  private LocalDate payoutDate;

  @Column(name = "status", nullable = false)
  private String status;

  @Column(name = "transaction_id", unique = true)
  private String transactionId;

  @Column(name = "created_at", nullable = false, updatable = false)
  private LocalDateTime createdAt;

  @Column(name = "updated_at", nullable = false)
  private LocalDateTime updatedAt;
  // <SPEC_FORGE:ENTITY:Payout:GENERATED:V1:END>
}
