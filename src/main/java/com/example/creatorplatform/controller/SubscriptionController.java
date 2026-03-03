package com.example.creatorplatform.controller;

import com.example.creatorplatform.dto.SubscriptionDto;
import com.example.creatorplatform.service.SubscriptionService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.UUID;

@RestController
@RequestMapping("/api/subscriptions")
@RequiredArgsConstructor
@Tag(name = "Subscription", description = "Subscription CRUD operations")
public class SubscriptionController {

  private final SubscriptionService service;

  // <SPEC_FORGE:CONTROLLER:Subscription:GENERATED:V1:START>
  @GetMapping
  @Operation(summary = "List all Subscription records")
  public Page<SubscriptionDto> findAll(Pageable pageable) {
    return service.findAll(pageable);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Find Subscription by ID")
  public ResponseEntity<SubscriptionDto> findById(@PathVariable UUID id) {
    return service.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  @Operation(summary = "Create a new Subscription")
  public ResponseEntity<SubscriptionDto> create(@RequestBody SubscriptionDto dto) {
    var created = service.create(dto);
    return ResponseEntity.created(URI.create("/api/subscriptions/" + created.getId())).body(created);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update Subscription by ID")
  public ResponseEntity<SubscriptionDto> update(
      @PathVariable UUID id, @RequestBody SubscriptionDto dto) {
    return service.update(id, dto)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Delete Subscription by ID")
  public ResponseEntity<Void> delete(@PathVariable UUID id) {
    return service.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }
  // <SPEC_FORGE:CONTROLLER:Subscription:GENERATED:V1:END>
}
