package com.example.creatorplatform.dto;

import java.time.LocalDate;
import java.util.UUID;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AnalyticsReportDto {

  private java.util.UUID id;
  private String dataJson;
  private LocalDate generatedDate;
  private String reportName;
  private java.time.LocalDateTime createdAt;
  private java.time.LocalDateTime updatedAt;
}
