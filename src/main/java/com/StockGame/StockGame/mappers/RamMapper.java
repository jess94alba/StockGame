package com.StockGame.StockGame.mappers;

import com.StockGame.StockGame.models.Ram;
import com.StockGame.StockGame.dtos.RamDto;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import java.util.List;

@Mapper(componentModel = "spring")
public interface RamMapper {
    RamMapper INSTANCE = Mappers.getMapper(RamMapper.class);

    RamDto toDto(Ram ram);
    Ram toEntity(RamDto ramDto);

    List<RamDto> toDtoList(List<Ram> rams);
    List<Ram> toEntityList(List<RamDto> ramDtos);
}
