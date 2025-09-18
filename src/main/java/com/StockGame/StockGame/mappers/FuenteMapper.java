package com.StockGame.StockGame.mappers;

import com.StockGame.StockGame.models.Fuente;
import com.StockGame.StockGame.dtos.FuenteDto;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import java.util.List;

@Mapper(componentModel = "spring")
public interface FuenteMapper {
    FuenteMapper INSTANCE = Mappers.getMapper(FuenteMapper.class);

    FuenteDto toDto(Fuente fuente);
    Fuente toEntity(FuenteDto fuenteDto);

    List<FuenteDto> toDtoList(List<Fuente> fuentes);
    List<Fuente> toEntityList(List<FuenteDto> fuenteDtos);
}
