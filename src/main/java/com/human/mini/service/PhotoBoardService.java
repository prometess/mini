package com.human.mini.service;
import java.util.List;
import org.springframework.web.multipart.MultipartFile;
import com.human.mini.vo.PageVO;
import com.human.mini.vo.PhotoBoardVO;

public interface PhotoBoardService {
    void insertPhotoBoard(PhotoBoardVO boardvo, MultipartFile[] files);
    List<PhotoBoardVO> getBoardList(PageVO pagevo);
    void deletePhotoBoard(Long id);
    PhotoBoardVO detailPhotoBoard(Long id);
    void updatePhotoBoard(PhotoBoardVO boardvo);
    int getCount();
}
