package com.example.creatorplatform.service;

import com.example.creatorplatform.domain.Creator;
import com.example.creatorplatform.dto.CreatorDto;
import com.example.creatorplatform.mapper.CreatorMapper;
import com.example.creatorplatform.repository.CreatorRepository;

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
public class CreatorService {

  private final CreatorRepository repository;
  private final CreatorMapper mapper;

  // <SPEC_FORGE:SERVICE:Creator:GENERATED:V1:START>
  public Page<CreatorDto> findAll(Pageable pageable) {
    return repository.findAll(pageable).map(mapper::toDto);
    
  }

  public Optional<CreatorDto> findById(UUID id) {
    return repository.findById(id).map(mapper::toDto);
  }

  @Transactional
  public CreatorDto create(CreatorDto dto) {
    return mapper.toDto(repository.save(mapper.toEntity(dto)));
  }

  @Transactional
  public Optional<CreatorDto> update(UUID id, CreatorDto dto) {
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
  // <SPEC_FORGE:SERVICE:Creator:GENERATED:V1:END>
}
