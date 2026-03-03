package com.example.creatorplatform.dto;

import java.util.UUID;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreatorDto {

  private java.util.UUID id;
  private String bio;
  private String email;
  private Boolean isActive;
  private String name;
  private String payoutDetails;
  private java.time.LocalDateTime createdAt;
  private java.time.LocalDateTime updatedAt;
}
