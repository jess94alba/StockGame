package com.StockGame.StockGame.mappers;

import com.StockGame.StockGame.models.Usuario;
import com.StockGame.StockGame.dtos.UsuarioDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;
import java.util.List;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {
    UsuarioMapper INSTANCE = Mappers.getMapper(UsuarioMapper.class);

    @Mapping(source = "tokenUsado.token", target = "tokenUsado")
    UsuarioDto toDto(Usuario usuario);

    Usuario toEntity(UsuarioDto usuarioDto);

    List<UsuarioDto> toDtoList(List<Usuario> usuarios);
    List<Usuario> toEntityList(List<UsuarioDto> usuarioDtos);
}
