package com.example.creatorplatform.service;

import com.example.creatorplatform.domain.Payout;
import com.example.creatorplatform.dto.PayoutDto;
import com.example.creatorplatform.mapper.PayoutMapper;
import com.example.creatorplatform.repository.PayoutRepository;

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
public class PayoutService {

  private final PayoutRepository repository;
  private final PayoutMapper mapper;

  // <SPEC_FORGE:SERVICE:Payout:GENERATED:V1:START>
  public Page<PayoutDto> findAll(Pageable pageable) {
    return repository.findAll(pageable).map(mapper::toDto);
    
  }

  public Optional<PayoutDto> findById(UUID id) {
    return repository.findById(id).map(mapper::toDto);
  }

  @Transactional
  public PayoutDto create(PayoutDto dto) {
    return mapper.toDto(repository.save(mapper.toEntity(dto)));
  }

  @Transactional
  public Optional<PayoutDto> update(UUID id, PayoutDto dto) {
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
  // <SPEC_FORGE:SERVICE:Payout:GENERATED:V1:END>
}
