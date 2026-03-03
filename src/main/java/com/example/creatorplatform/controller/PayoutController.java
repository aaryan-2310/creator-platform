package com.example.creatorplatform.controller;

import com.example.creatorplatform.dto.PayoutDto;
import com.example.creatorplatform.service.PayoutService;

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
@RequestMapping("/api/payouts")
@RequiredArgsConstructor
@Tag(name = "Payout", description = "Payout CRUD operations")
public class PayoutController {

  private final PayoutService service;

  // <SPEC_FORGE:CONTROLLER:Payout:GENERATED:V1:START>
  @GetMapping
  @Operation(summary = "List all Payout records")
  public Page<PayoutDto> findAll(Pageable pageable) {
    return service.findAll(pageable);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Find Payout by ID")
  public ResponseEntity<PayoutDto> findById(@PathVariable UUID id) {
    return service.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  @Operation(summary = "Create a new Payout")
  public ResponseEntity<PayoutDto> create(@RequestBody PayoutDto dto) {
    var created = service.create(dto);
    return ResponseEntity.created(URI.create("/api/payouts/" + created.getId())).body(created);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update Payout by ID")
  public ResponseEntity<PayoutDto> update(
      @PathVariable UUID id, @RequestBody PayoutDto dto) {
    return service.update(id, dto)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Delete Payout by ID")
  public ResponseEntity<Void> delete(@PathVariable UUID id) {
    return service.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }
  // <SPEC_FORGE:CONTROLLER:Payout:GENERATED:V1:END>
}
