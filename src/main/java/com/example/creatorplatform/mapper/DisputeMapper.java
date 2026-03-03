package com.example.creatorplatform.mapper;

import com.example.creatorplatform.domain.Dispute;
import com.example.creatorplatform.dto.DisputeDto;

import org.mapstruct.*;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        injectionStrategy = InjectionStrategy.CONSTRUCTOR,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface DisputeMapper {

  DisputeDto toDto(Dispute entity);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  Dispute toEntity(DisputeDto dto);
}
