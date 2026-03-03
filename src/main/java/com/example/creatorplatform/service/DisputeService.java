package com.example.creatorplatform.service;

import com.example.creatorplatform.domain.Dispute;
import com.example.creatorplatform.dto.DisputeDto;
import com.example.creatorplatform.mapper.DisputeMapper;
import com.example.creatorplatform.repository.DisputeRepository;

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
public class DisputeService {

  private final DisputeRepository repository;
  private final DisputeMapper mapper;

  // <SPEC_FORGE:SERVICE:Dispute:GENERATED:V1:START>
  public Page<DisputeDto> findAll(Pageable pageable) {
    return repository.findAll(pageable).map(mapper::toDto);
    
  }

  public Optional<DisputeDto> findById(UUID id) {
    return repository.findById(id).map(mapper::toDto);
  }

  @Transactional
  public DisputeDto create(DisputeDto dto) {
    return mapper.toDto(repository.save(mapper.toEntity(dto)));
  }

  @Transactional
  public Optional<DisputeDto> update(UUID id, DisputeDto dto) {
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
  // <SPEC_FORGE:SERVICE:Dispute:GENERATED:V1:END>
}
