package com.StockGame.StockGame.mappers;

import com.StockGame.StockGame.models.TarjetaVideo;
import com.StockGame.StockGame.dtos.TarjetaVideoDto;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import java.util.List;

@Mapper(componentModel = "spring")
public interface TarjetaVideoMapper {
    TarjetaVideoMapper INSTANCE = Mappers.getMapper(TarjetaVideoMapper.class);

    TarjetaVideoDto toDto(TarjetaVideo tarjeta);
    TarjetaVideo toEntity(TarjetaVideoDto tarjetaDto);

    List<TarjetaVideoDto> toDtoList(List<TarjetaVideo> tarjetas);
    List<TarjetaVideo> toEntityList(List<TarjetaVideoDto> tarjetaDtos);
}
