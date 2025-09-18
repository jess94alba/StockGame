package com.StockGame.StockGame.mappers;

import com.StockGame.StockGame.models.Pedido;
import com.StockGame.StockGame.dtos.PedidoDto;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import java.util.List;

@Mapper(componentModel = "spring")
public interface PedidoMapper {
    PedidoMapper INSTANCE = Mappers.getMapper(PedidoMapper.class);

    PedidoDto toDto(Pedido pedido);
    Pedido toEntity(PedidoDto pedidoDto);

    List<PedidoDto> toDtoList(List<Pedido> pedidos);
    List<Pedido> toEntityList(List<PedidoDto> pedidoDtos);
}
