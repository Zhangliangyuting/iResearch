package com.lychee.controller.board;

import com.lychee.dto.board.AddBoardDTO;
import com.lychee.dto.board.UpdateBoardDTO;
import com.lychee.result.Result;
import com.lychee.service.business.board.BoardBusinessService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/board")
@RequiredArgsConstructor
public class BoardController {

    private final BoardBusinessService boardBusinessService;

    @GetMapping
    public ResponseEntity<Result> getBoardList(){
        return boardBusinessService.getBoardInfoList();
    }

    @PreAuthorize("hasAnyAuthority('board:detail:any')")
    @GetMapping("/detail")
    public ResponseEntity<Result> getAllBoardDetail() {
        return boardBusinessService.getAllBoardDetail();
    }

    @PreAuthorize("hasAnyAuthority('board:update:any')")
    @PutMapping("/update")
    public ResponseEntity<Result> updateBoard(
            @Validated @RequestBody UpdateBoardDTO dto
            ) {

        return boardBusinessService.updateBoard(dto);
    }

    @PreAuthorize("hasAnyAuthority('board:add:any')")
    @PostMapping("/add")
    public ResponseEntity<Result> addBoard(
            @Validated @RequestBody AddBoardDTO dto
            ) {
        return boardBusinessService.addBoard(dto);
    }

}
