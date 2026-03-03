package com.example.creatorplatform.service;

import com.example.creatorplatform.domain.Subscription;
import com.example.creatorplatform.dto.SubscriptionDto;
import com.example.creatorplatform.mapper.SubscriptionMapper;
import com.example.creatorplatform.repository.SubscriptionRepository;
import com.example.creatorplatform.service.SubscriptionService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SubscriptionServiceTest {

  @Mock private SubscriptionRepository repository;
  @Mock private SubscriptionMapper mapper;
  @InjectMocks private SubscriptionService service;

  @Test
  void findAll_returnsMappedDtos() {
    var entity = new Subscription();
    var dto = new SubscriptionDto();
    when(repository.findAll(any(Pageable.class)))
        .thenReturn(new PageImpl<>(java.util.List.of(entity)));
    when(mapper.toDto(entity)).thenReturn(dto);

    assertThat(service.findAll(PageRequest.of(0, 20)).getContent()).containsExactly(dto);
  }
}
