package com.example.creatorplatform.domain;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "contents")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Content implements Serializable {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  @Column(name = "id", updatable = false, nullable = false)
  private java.util.UUID id;

  // <SPEC_FORGE:ENTITY:Content:GENERATED:V1:START>
  @Column(name = "content_type", nullable = false)
  private String contentType;

  @Column(name = "description")
  private String description;

  @Column(name = "is_paid", nullable = false)
  private Boolean isPaid;

  @Column(name = "price")
  private BigDecimal price;

  @Column(name = "publish_date", nullable = false)
  private LocalDate publishDate;

  @Column(name = "title", nullable = false)
  private String title;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "creator_id")
  private Creator creator;

  @Column(name = "created_at", nullable = false, updatable = false)
  private LocalDateTime createdAt;

  @Column(name = "updated_at", nullable = false)
  private LocalDateTime updatedAt;
  // <SPEC_FORGE:ENTITY:Content:GENERATED:V1:END>
}
