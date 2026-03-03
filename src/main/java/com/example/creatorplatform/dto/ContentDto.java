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
public class ContentDto {

  private java.util.UUID id;
  private String contentType;
  private String description;
  private Boolean isPaid;
  private BigDecimal price;
  private LocalDate publishDate;
  private String title;
  private java.time.LocalDateTime createdAt;
  private java.time.LocalDateTime updatedAt;
}
