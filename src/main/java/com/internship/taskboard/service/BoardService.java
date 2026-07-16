package com.internship.taskboard.service;

import com.internship.taskboard.model.Board;
import com.internship.taskboard.repository.BoardRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BoardService {
    private final BoardRepository boardRepository;

    public BoardService(BoardRepository boardRepository) {
        this.boardRepository = boardRepository;
    }

    public List<Board> getAllBoards() {
        return boardRepository.findAll();
    }

    public Board getBoardById(long id) {
        return boardRepository.findById(id).orElseThrow(() -> new RuntimeException("Board not found"));
    }

    public Board createBoard(Board board) {
        return boardRepository.save(board);
    }

    public Board updateBoard(Long id ,Board updatedBoard) {
        Board board = getBoardById(id);
        board.setName(updatedBoard.getName());
        return boardRepository.save(board);
    }

    public void deleteBoardById(long id) {
        boardRepository.deleteById(id);
    }
}
