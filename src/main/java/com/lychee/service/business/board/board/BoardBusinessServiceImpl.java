package com.lychee.service.business.board.board;

import com.lychee.domain.board.Board;
import com.lychee.dto.board.AddBoardDTO;
import com.lychee.dto.board.UpdateBoardDTO;
import com.lychee.enums.StatusEnum;
import com.lychee.result.Result;
import com.lychee.result.ResultResponse;
import com.lychee.service.builder.VOBuilder;
import com.lychee.service.business.board.BoardBusinessService;
import com.lychee.service.data.board.BoardService;
import com.lychee.service.validator.BoardValidator;
import com.lychee.vo.board.BoardInfosItemVO;
import com.lychee.vo.board.BoardInfosVO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BoardBusinessServiceImpl implements BoardBusinessService {

    private final BoardService boardService;
    private final VOBuilder VOBuilder;

    @Override
    public ResponseEntity<Result> getBoardInfoList() {
        BoardInfosVO boardInfosVO = new BoardInfosVO();
        List<BoardInfosItemVO> boardInfosItems = new ArrayList<>();
        List<Board> allBoard = boardService.getAllBoard(StatusEnum.NORMAL);
        boardInfosVO.setTotalCount((long) allBoard.size());
        for (Board board : allBoard) {
            BoardInfosItemVO boardInfosItemVO = VOBuilder.buildBoardInfosItemVO(board);
            boardInfosItems.add(boardInfosItemVO);
        }
        boardInfosVO.setBoardInfos(boardInfosItems);
        return ResultResponse.success(boardInfosVO);
    }

    @Override
    public ResponseEntity<Result> getAllBoardDetail() {

        return ResultResponse.success(
                boardService.getAllBoard(StatusEnum.NULL)
        );
    }

    @Override
    public ResponseEntity<Result> updateBoard(UpdateBoardDTO dto) {

        System.out.println("UpdateBoardDTO: " + dto);
        Board board = new Board();
//        board = boardService.getBoardById(dto.getId());
        BeanUtils.copyProperties(dto, board);
        System.out.println(board.getStatus().getValue());
        System.out.println("board: " + board);
        boardService.updateBoard(board);
        return ResultResponse.success(null);
    }

    @Override
    public ResponseEntity<Result> addBoard(AddBoardDTO dto) {

        Board board = new Board();
        BeanUtils.copyProperties(dto, board);
        board.setStatus(StatusEnum.NORMAL);
        board.setCreateTime(new Date());
        boardService.addBoard(board);
        return ResultResponse.success(null);
    }
}
