package com.example.creatorplatform.mapper;

import com.example.creatorplatform.domain.Creator;
import com.example.creatorplatform.dto.CreatorDto;

import org.mapstruct.*;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        injectionStrategy = InjectionStrategy.CONSTRUCTOR,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface CreatorMapper {

  CreatorDto toDto(Creator entity);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  Creator toEntity(CreatorDto dto);
}
