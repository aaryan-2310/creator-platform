package com.example.creatorplatform.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SubscriptionDto {

  private java.util.UUID id;
  private BigDecimal amount;
  private LocalDate endDate;
  private LocalDate startDate;
  private String status;
  private java.time.LocalDateTime createdAt;
  private java.time.LocalDateTime updatedAt;
}
