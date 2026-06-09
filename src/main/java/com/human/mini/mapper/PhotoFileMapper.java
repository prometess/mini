package com.human.mini.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.human.mini.vo.PhotoFileVO;

@Mapper
public interface PhotoFileMapper {
    void insertFile(PhotoFileVO boatdFileVO);
    List<PhotoFileVO> fineByBoardId(Long boardId);
}
