package com.example.creatorplatform.mapper;

import com.example.creatorplatform.domain.Subscription;
import com.example.creatorplatform.dto.SubscriptionDto;

import org.mapstruct.*;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        injectionStrategy = InjectionStrategy.CONSTRUCTOR,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface SubscriptionMapper {

  SubscriptionDto toDto(Subscription entity);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  Subscription toEntity(SubscriptionDto dto);
}
