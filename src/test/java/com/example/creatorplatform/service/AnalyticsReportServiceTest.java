package com.example.creatorplatform.service;

import com.example.creatorplatform.domain.AnalyticsReport;
import com.example.creatorplatform.dto.AnalyticsReportDto;
import com.example.creatorplatform.mapper.AnalyticsReportMapper;
import com.example.creatorplatform.repository.AnalyticsReportRepository;
import com.example.creatorplatform.service.AnalyticsReportService;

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
class AnalyticsReportServiceTest {

  @Mock private AnalyticsReportRepository repository;
  @Mock private AnalyticsReportMapper mapper;
  @InjectMocks private AnalyticsReportService service;

  @Test
  void findAll_returnsMappedDtos() {
    var entity = new AnalyticsReport();
    var dto = new AnalyticsReportDto();
    when(repository.findAll(any(Pageable.class)))
        .thenReturn(new PageImpl<>(java.util.List.of(entity)));
    when(mapper.toDto(entity)).thenReturn(dto);

    assertThat(service.findAll(PageRequest.of(0, 20)).getContent()).containsExactly(dto);
  }
}
