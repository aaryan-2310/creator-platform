package com.example.creatorplatform.controller;

import com.example.creatorplatform.dto.ContentDto;
import com.example.creatorplatform.service.ContentService;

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
@RequestMapping("/api/contents")
@RequiredArgsConstructor
@Tag(name = "Content", description = "Content CRUD operations")
public class ContentController {

  private final ContentService service;

  // <SPEC_FORGE:CONTROLLER:Content:GENERATED:V1:START>
  @GetMapping
  @Operation(summary = "List all Content records")
  public Page<ContentDto> findAll(Pageable pageable) {
    return service.findAll(pageable);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Find Content by ID")
  public ResponseEntity<ContentDto> findById(@PathVariable UUID id) {
    return service.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  @Operation(summary = "Create a new Content")
  public ResponseEntity<ContentDto> create(@RequestBody ContentDto dto) {
    var created = service.create(dto);
    return ResponseEntity.created(URI.create("/api/contents/" + created.getId())).body(created);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update Content by ID")
  public ResponseEntity<ContentDto> update(
      @PathVariable UUID id, @RequestBody ContentDto dto) {
    return service.update(id, dto)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Delete Content by ID")
  public ResponseEntity<Void> delete(@PathVariable UUID id) {
    return service.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }
  // <SPEC_FORGE:CONTROLLER:Content:GENERATED:V1:END>
}
