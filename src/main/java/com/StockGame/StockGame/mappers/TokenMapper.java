package com.StockGame.StockGame.mappers;

import com.StockGame.StockGame.models.Token;
import com.StockGame.StockGame.dtos.TokenDto;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import java.util.List;

@Mapper(componentModel = "spring")
public interface TokenMapper {
    TokenMapper INSTANCE = Mappers.getMapper(TokenMapper.class);

    TokenDto toDto(Token token);
    Token toEntity(TokenDto tokenDto);

    List<TokenDto> toDtoList(List<Token> tokens);
    List<Token> toEntityList(List<TokenDto> tokenDtos);
}

