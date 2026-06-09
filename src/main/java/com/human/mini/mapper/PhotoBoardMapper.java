package com.human.mini.mapper;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import com.human.mini.vo.PageVO;
import com.human.mini.vo.PhotoBoardVO;

@Mapper
public interface PhotoBoardMapper {
    public void insertBoard(PhotoBoardVO boardvo);
    List<PhotoBoardVO> selectBoardList(PageVO pagevo);
    void deleteById(Long id);
    PhotoBoardVO getBoardById(Long id);
    void updateById(PhotoBoardVO boardvo);
    int getCount();
}
