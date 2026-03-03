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
public class PayoutDto {

  private java.util.UUID id;
  private BigDecimal amount;
  private LocalDate payoutDate;
  private String status;
  private String transactionId;
  private java.time.LocalDateTime createdAt;
  private java.time.LocalDateTime updatedAt;
}
