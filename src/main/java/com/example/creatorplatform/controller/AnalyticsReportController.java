package com.example.creatorplatform.controller;

import com.example.creatorplatform.dto.AnalyticsReportDto;
import com.example.creatorplatform.service.AnalyticsReportService;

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
@RequestMapping("/api/analytics-reports")
@RequiredArgsConstructor
@Tag(name = "AnalyticsReport", description = "AnalyticsReport CRUD operations")
public class AnalyticsReportController {

  private final AnalyticsReportService service;

  // <SPEC_FORGE:CONTROLLER:AnalyticsReport:GENERATED:V1:START>
  @GetMapping
  @Operation(summary = "List all AnalyticsReport records")
  public Page<AnalyticsReportDto> findAll(Pageable pageable) {
    return service.findAll(pageable);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Find AnalyticsReport by ID")
  public ResponseEntity<AnalyticsReportDto> findById(@PathVariable UUID id) {
    return service.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  @Operation(summary = "Create a new AnalyticsReport")
  public ResponseEntity<AnalyticsReportDto> create(@RequestBody AnalyticsReportDto dto) {
    var created = service.create(dto);
    return ResponseEntity.created(URI.create("/api/analytics-reports/" + created.getId())).body(created);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update AnalyticsReport by ID")
  public ResponseEntity<AnalyticsReportDto> update(
      @PathVariable UUID id, @RequestBody AnalyticsReportDto dto) {
    return service.update(id, dto)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Delete AnalyticsReport by ID")
  public ResponseEntity<Void> delete(@PathVariable UUID id) {
    return service.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }
  // <SPEC_FORGE:CONTROLLER:AnalyticsReport:GENERATED:V1:END>
}
