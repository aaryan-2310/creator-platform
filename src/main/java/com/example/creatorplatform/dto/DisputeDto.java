package com.example.creatorplatform.dto;

import java.time.LocalDate;
import java.util.UUID;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DisputeDto {

  private java.util.UUID id;
  private LocalDate disputeDate;
  private String reason;
  private String resolution;
  private String status;
  private java.time.LocalDateTime createdAt;
  private java.time.LocalDateTime updatedAt;
}
