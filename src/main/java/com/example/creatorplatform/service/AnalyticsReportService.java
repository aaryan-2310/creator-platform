package com.example.creatorplatform.service;

import com.example.creatorplatform.domain.AnalyticsReport;
import com.example.creatorplatform.dto.AnalyticsReportDto;
import com.example.creatorplatform.mapper.AnalyticsReportMapper;
import com.example.creatorplatform.repository.AnalyticsReportRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AnalyticsReportService {

  private final AnalyticsReportRepository repository;
  private final AnalyticsReportMapper mapper;

  // <SPEC_FORGE:SERVICE:AnalyticsReport:GENERATED:V1:START>
  public Page<AnalyticsReportDto> findAll(Pageable pageable) {
    return repository.findAll(pageable).map(mapper::toDto);
    
  }

  public Optional<AnalyticsReportDto> findById(UUID id) {
    return repository.findById(id).map(mapper::toDto);
  }

  @Transactional
  public AnalyticsReportDto create(AnalyticsReportDto dto) {
    return mapper.toDto(repository.save(mapper.toEntity(dto)));
  }

  @Transactional
  public Optional<AnalyticsReportDto> update(UUID id, AnalyticsReportDto dto) {
    return repository.findById(id)
        .map(existing -> {
          mapper.toDto(existing); // merge fields here
          return mapper.toDto(repository.save(existing));
        });
  }

  @Transactional
  public boolean delete(UUID id) {
    if (!repository.existsById(id)) return false;
    repository.deleteById(id);
    return true;
  }
  // <SPEC_FORGE:SERVICE:AnalyticsReport:GENERATED:V1:END>
}
