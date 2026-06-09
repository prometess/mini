package com.human.mini.service;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.human.mini.mapper.PhotoBoardMapper;
import com.human.mini.mapper.PhotoFileMapper;
import com.human.mini.util.FileUploadUtil;
import com.human.mini.vo.PageVO;
import com.human.mini.vo.PhotoBoardVO;
import com.human.mini.vo.PhotoFileVO;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class PhotoBoardServiceImpl implements PhotoBoardService{
    private final PhotoBoardMapper photoboardmapper;
    private final PhotoFileMapper photofilemapper;
    
    @Override
    public void insertPhotoBoard(PhotoBoardVO boardvo, MultipartFile[] files) {
        System.out.println("전 : "+ boardvo.getId());
        photoboardmapper.insertBoard(boardvo);
        System.out.println("후 :"+boardvo.getId());
        Long boardId = boardvo.getId();
        String uploadPath = "c:/upload";
        List<PhotoFileVO> fileList = FileUploadUtil.saveFiles(files, uploadPath);
        for(PhotoFileVO f : fileList){
            f.setBoardId(boardId);
            photofilemapper.insertFile(f);
        }
    }

    @Override
    public List<PhotoBoardVO> getBoardList(PageVO pagevo) {
        List<PhotoBoardVO> boardlist = photoboardmapper.selectBoardList((pagevo));
        return boardlist;
    }

    @Override
    public void deletePhotoBoard(Long id) {
        System.out.println("서비스단에서 삭제요청 처리");
        photoboardmapper.deleteById(id);
    }

    @Override
    public PhotoBoardVO detailPhotoBoard(Long id) {
        PhotoBoardVO boardvo = photoboardmapper.getBoardById(id);
        List<PhotoFileVO> flist = photofilemapper.fineByBoardId(id);
        boardvo.setFlist(flist);
        return boardvo;
    }

    @Override
    public void updatePhotoBoard(PhotoBoardVO boardvo) {
        photoboardmapper.updateById((boardvo));
    }

    @Override
    public int getCount() {
        return photoboardmapper.getCount();
    }
    
}
