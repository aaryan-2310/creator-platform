package com.example.creatorplatform.controller;

import com.example.creatorplatform.dto.DisputeDto;
import com.example.creatorplatform.service.DisputeService;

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
@RequestMapping("/api/disputes")
@RequiredArgsConstructor
@Tag(name = "Dispute", description = "Dispute CRUD operations")
public class DisputeController {

  private final DisputeService service;

  // <SPEC_FORGE:CONTROLLER:Dispute:GENERATED:V1:START>
  @GetMapping
  @Operation(summary = "List all Dispute records")
  public Page<DisputeDto> findAll(Pageable pageable) {
    return service.findAll(pageable);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Find Dispute by ID")
  public ResponseEntity<DisputeDto> findById(@PathVariable UUID id) {
    return service.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  @Operation(summary = "Create a new Dispute")
  public ResponseEntity<DisputeDto> create(@RequestBody DisputeDto dto) {
    var created = service.create(dto);
    return ResponseEntity.created(URI.create("/api/disputes/" + created.getId())).body(created);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update Dispute by ID")
  public ResponseEntity<DisputeDto> update(
      @PathVariable UUID id, @RequestBody DisputeDto dto) {
    return service.update(id, dto)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Delete Dispute by ID")
  public ResponseEntity<Void> delete(@PathVariable UUID id) {
    return service.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }
  // <SPEC_FORGE:CONTROLLER:Dispute:GENERATED:V1:END>
}
