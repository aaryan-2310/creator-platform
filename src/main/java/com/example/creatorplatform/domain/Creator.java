package com.example.creatorplatform.domain;

import java.util.UUID;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "creators")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Creator implements Serializable {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  @Column(name = "id", updatable = false, nullable = false)
  private java.util.UUID id;

  // <SPEC_FORGE:ENTITY:Creator:GENERATED:V1:START>
  @Column(name = "bio")
  private String bio;

  @Column(name = "email", nullable = false, unique = true)
  private String email;

  @Column(name = "is_active", nullable = false)
  private Boolean isActive;

  @Column(name = "name", nullable = false)
  private String name;

  @Column(name = "payout_details")
  private String payoutDetails;

  @Column(name = "created_at", nullable = false, updatable = false)
  private LocalDateTime createdAt;

  @Column(name = "updated_at", nullable = false)
  private LocalDateTime updatedAt;
  // <SPEC_FORGE:ENTITY:Creator:GENERATED:V1:END>
}
