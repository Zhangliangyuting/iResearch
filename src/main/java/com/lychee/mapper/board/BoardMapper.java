package com.lychee.mapper.board;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lychee.domain.board.Board;
import com.lychee.enums.StatusEnum;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface BoardMapper extends BaseMapper<Board> {

}
