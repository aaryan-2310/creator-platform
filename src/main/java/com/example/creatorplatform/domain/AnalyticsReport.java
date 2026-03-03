package com.example.creatorplatform.domain;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "analytics_reports")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AnalyticsReport implements Serializable {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  @Column(name = "id", updatable = false, nullable = false)
  private java.util.UUID id;

  // <SPEC_FORGE:ENTITY:AnalyticsReport:GENERATED:V1:START>
  @Column(name = "data_json", nullable = false)
  private String dataJson;

  @Column(name = "generated_date", nullable = false)
  private LocalDate generatedDate;

  @Column(name = "report_name", nullable = false)
  private String reportName;

  @Column(name = "created_at", nullable = false, updatable = false)
  private LocalDateTime createdAt;

  @Column(name = "updated_at", nullable = false)
  private LocalDateTime updatedAt;
  // <SPEC_FORGE:ENTITY:AnalyticsReport:GENERATED:V1:END>
}
