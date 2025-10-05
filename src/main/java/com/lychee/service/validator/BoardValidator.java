package com.lychee.service.validator;

import com.lychee.domain.board.Board;
import com.lychee.enums.ResultCodeEnum;
import com.lychee.enums.StatusEnum;
import com.lychee.exception.BusinessException;
import com.lychee.service.data.board.BoardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class BoardValidator {

    private final BoardService boardService;

    public void checkBoardIds(List<Long> ids) {
        List<Long> boardIds = boardService.getAllBoard(StatusEnum.NORMAL)
                .stream()
                .map(Board::getId)
                .toList();
        if (ids.stream().noneMatch(boardIds::contains))
            throw new BusinessException(ResultCodeEnum.BOARD_NOT_EXISTS);
    }
}
