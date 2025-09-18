package com.StockGame.StockGame.mappers;

import com.StockGame.StockGame.models.Procesador;
import com.StockGame.StockGame.dtos.ProcesadorDto;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import java.util.List;

@Mapper(componentModel = "spring")
public interface ProcesadorMapper {
    ProcesadorMapper INSTANCE = Mappers.getMapper(ProcesadorMapper.class);

    ProcesadorDto toDto(Procesador procesador);
    Procesador toEntity(ProcesadorDto procesadorDto);

    List<ProcesadorDto> toDtoList(List<Procesador> procesadores);
    List<Procesador> toEntityList(List<ProcesadorDto> procesadorDtos);
}
