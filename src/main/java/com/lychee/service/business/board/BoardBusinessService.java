package com.lychee.service.business.board;

import com.lychee.dto.board.AddBoardDTO;
import com.lychee.dto.board.UpdateBoardDTO;
import com.lychee.result.Result;
import org.springframework.http.ResponseEntity;

public interface BoardBusinessService {

    ResponseEntity<Result> getBoardInfoList();

    ResponseEntity<Result> getAllBoardDetail();

    ResponseEntity<Result> updateBoard(UpdateBoardDTO dto);

    ResponseEntity<Result> addBoard(AddBoardDTO dto);
}
