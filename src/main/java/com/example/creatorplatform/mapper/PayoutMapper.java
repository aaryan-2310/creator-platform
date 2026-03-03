package com.example.creatorplatform.mapper;

import com.example.creatorplatform.domain.Payout;
import com.example.creatorplatform.dto.PayoutDto;

import org.mapstruct.*;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        injectionStrategy = InjectionStrategy.CONSTRUCTOR,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface PayoutMapper {

  PayoutDto toDto(Payout entity);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  Payout toEntity(PayoutDto dto);
}
