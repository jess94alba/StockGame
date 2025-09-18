package com.StockGame.StockGame.mappers;

import com.StockGame.StockGame.models.Disco;
import com.StockGame.StockGame.dtos.DiscoDto;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import java.util.List;

@Mapper(componentModel = "spring")
public interface DiscoMapper {
    DiscoMapper INSTANCE = Mappers.getMapper(DiscoMapper.class);

    DiscoDto toDto(Disco disco);
    Disco toEntity(DiscoDto discoDto);

    List<DiscoDto> toDtoList(List<Disco> discos);
    List<Disco> toEntityList(List<DiscoDto> discoDtos);
}
