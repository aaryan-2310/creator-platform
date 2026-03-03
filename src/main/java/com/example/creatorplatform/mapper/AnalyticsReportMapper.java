package com.example.creatorplatform.mapper;

import com.example.creatorplatform.domain.AnalyticsReport;
import com.example.creatorplatform.dto.AnalyticsReportDto;

import org.mapstruct.*;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        injectionStrategy = InjectionStrategy.CONSTRUCTOR,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface AnalyticsReportMapper {

  AnalyticsReportDto toDto(AnalyticsReport entity);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  AnalyticsReport toEntity(AnalyticsReportDto dto);
}
