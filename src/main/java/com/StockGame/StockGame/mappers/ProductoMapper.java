package com.StockGame.StockGame.mappers;

import com.StockGame.StockGame.models.Producto;
import com.StockGame.StockGame.dtos.ProductoDto;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductoMapper {
    ProductoMapper INSTANCE = Mappers.getMapper(ProductoMapper.class);

    ProductoDto toDto(Producto producto);
    Producto toEntity(ProductoDto productoDto);

    List<ProductoDto> toDtoList(List<Producto> productos);
    List<Producto> toEntityList(List<ProductoDto> productoDtos);
}
