package com.StockGame.StockGame.services;

import com.StockGame.StockGame.models.*;
import com.StockGame.StockGame.repositories.*;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class BoardService {
    private final BoardRepository repo;
    public BoardService(BoardRepository repo){ this.repo = repo; }
    public Board save(Board board){ return repo.save(board); }
    public List<Board> findAll(){ return repo.findAll(); }
    public Optional<Board> findById(Long id){ return repo.findById(id); }
}
