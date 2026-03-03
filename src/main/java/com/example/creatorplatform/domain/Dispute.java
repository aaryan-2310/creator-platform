package com.example.creatorplatform.domain;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "disputes")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Dispute implements Serializable {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  @Column(name = "id", updatable = false, nullable = false)
  private java.util.UUID id;

  // <SPEC_FORGE:ENTITY:Dispute:GENERATED:V1:START>
  @Column(name = "dispute_date", nullable = false)
  private LocalDate disputeDate;

  @Column(name = "reason", nullable = false)
  private String reason;

  @Column(name = "resolution")
  private String resolution;

  @Column(name = "status", nullable = false)
  private String status;

  @Column(name = "created_at", nullable = false, updatable = false)
  private LocalDateTime createdAt;

  @Column(name = "updated_at", nullable = false)
  private LocalDateTime updatedAt;
  // <SPEC_FORGE:ENTITY:Dispute:GENERATED:V1:END>
}
