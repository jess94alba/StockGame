package com.StockGame.StockGame.mappers;

import com.StockGame.StockGame.models.Ensamblaje;
import com.StockGame.StockGame.dtos.EnsamblajeDto;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import java.util.List;

@Mapper(componentModel = "spring")
public interface EnsamblajeMapper {
    EnsamblajeMapper INSTANCE = Mappers.getMapper(EnsamblajeMapper.class);

    EnsamblajeDto toDto(Ensamblaje ensamblaje);
    Ensamblaje toEntity(EnsamblajeDto ensamblajeDto);

    List<EnsamblajeDto> toDtoList(List<Ensamblaje> ensamblajes);
    List<Ensamblaje> toEntityList(List<EnsamblajeDto> ensamblajeDtos);
}
