package com.example.creatorplatform.service;

import com.example.creatorplatform.domain.Subscription;
import com.example.creatorplatform.dto.SubscriptionDto;
import com.example.creatorplatform.mapper.SubscriptionMapper;
import com.example.creatorplatform.repository.SubscriptionRepository;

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
public class SubscriptionService {

  private final SubscriptionRepository repository;
  private final SubscriptionMapper mapper;

  // <SPEC_FORGE:SERVICE:Subscription:GENERATED:V1:START>
  public Page<SubscriptionDto> findAll(Pageable pageable) {
    return repository.findAll(pageable).map(mapper::toDto);
    
  }

  public Optional<SubscriptionDto> findById(UUID id) {
    return repository.findById(id).map(mapper::toDto);
  }

  @Transactional
  public SubscriptionDto create(SubscriptionDto dto) {
    return mapper.toDto(repository.save(mapper.toEntity(dto)));
  }

  @Transactional
  public Optional<SubscriptionDto> update(UUID id, SubscriptionDto dto) {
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
  // <SPEC_FORGE:SERVICE:Subscription:GENERATED:V1:END>
}
