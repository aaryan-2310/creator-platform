package com.example.creatorplatform.controller;

import com.example.creatorplatform.dto.CreatorDto;
import com.example.creatorplatform.service.CreatorService;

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
@RequestMapping("/api/creators")
@RequiredArgsConstructor
@Tag(name = "Creator", description = "Creator CRUD operations")
public class CreatorController {

  private final CreatorService service;

  // <SPEC_FORGE:CONTROLLER:Creator:GENERATED:V1:START>
  @GetMapping
  @Operation(summary = "List all Creator records")
  public Page<CreatorDto> findAll(Pageable pageable) {
    return service.findAll(pageable);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Find Creator by ID")
  public ResponseEntity<CreatorDto> findById(@PathVariable UUID id) {
    return service.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  @Operation(summary = "Create a new Creator")
  public ResponseEntity<CreatorDto> create(@RequestBody CreatorDto dto) {
    var created = service.create(dto);
    return ResponseEntity.created(URI.create("/api/creators/" + created.getId())).body(created);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update Creator by ID")
  public ResponseEntity<CreatorDto> update(
      @PathVariable UUID id, @RequestBody CreatorDto dto) {
    return service.update(id, dto)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Delete Creator by ID")
  public ResponseEntity<Void> delete(@PathVariable UUID id) {
    return service.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }
  // <SPEC_FORGE:CONTROLLER:Creator:GENERATED:V1:END>
}
