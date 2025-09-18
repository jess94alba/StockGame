package com.StockGame.StockGame.mappers;

import com.StockGame.StockGame.models.Board;
import com.StockGame.StockGame.dtos.BoardDto;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import java.util.List;

@Mapper(componentModel = "spring")
public interface BoardMapper {
    BoardMapper INSTANCE = Mappers.getMapper(BoardMapper.class);

    BoardDto toDto(Board board);
    Board toEntity(BoardDto boardDto);

    List<BoardDto> toDtoList(List<Board> boards);
    List<Board> toEntityList(List<BoardDto> boardDtos);
}


