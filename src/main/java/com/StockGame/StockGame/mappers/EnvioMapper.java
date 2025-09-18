package com.StockGame.StockGame.mappers;

import com.StockGame.StockGame.models.Envio;
import com.StockGame.StockGame.dtos.EnvioDto;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import java.util.List;

@Mapper(componentModel = "spring")
public interface EnvioMapper {
    EnvioMapper INSTANCE = Mappers.getMapper(EnvioMapper.class);

    EnvioDto toDto(Envio envio);
    Envio toEntity(EnvioDto envioDto);

    List<EnvioDto> toDtoList(List<Envio> envios);
    List<Envio> toEntityList(List<EnvioDto> envioDtos);
}