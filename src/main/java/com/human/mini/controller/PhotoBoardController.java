package com.human.mini.controller;
import java.io.File;
import java.util.List;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import com.human.mini.service.PhotoBoardService;
import com.human.mini.vo.PageVO;
import com.human.mini.vo.PhotoBoardVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.bind.annotation.PostMapping;
import lombok.AllArgsConstructor;



@Controller
@AllArgsConstructor
public class PhotoBoardController {

    private final PhotoBoardService boardservice;

    @GetMapping("/boards")
    public String getMethodName(@ModelAttribute PageVO pagevo, Model model) {
        int totalCount = boardservice.getCount();
        System.out.println("페이지전"+pagevo.toString());
        pagevo.pageInfo(totalCount);
        System.out.println("페이지후"+pagevo.toString());

        List<PhotoBoardVO> boardlist = boardservice.getBoardList(pagevo);
        model.addAttribute("boards", boardlist);
        model.addAttribute("pageVO", pagevo);
        return "photoBoard/list";
    }
    
    @PostMapping("/boards")
    public String postMethodName(@ModelAttribute PhotoBoardVO baardvo, 
        @RequestParam("files") MultipartFile[] files) {
            boardservice.insertPhotoBoard(baardvo, files);
        return "redirect:/boards";
    }
    
    @GetMapping("/boards/write")
    public String photoBoardWrite() {
        return "photoboard/write";
    }

    @GetMapping("/boards/delete/{id}")
    public String deletePhotoBoard(@PathVariable("id") Long id) {
        boardservice.deletePhotoBoard(id);
        return "redirect:/boards";
    }

    @GetMapping("boards/{id}")
    public String getMethodName(@PathVariable("id") Long id, Model model) {
        model.addAttribute("photoboard", boardservice.detailPhotoBoard(id));
        return "photoboard/detail";
    }

    @GetMapping("/boards/edit/{id}")
    public String getBoardEdit(@PathVariable("id") Long id, Model model) {
        model.addAttribute("board", boardservice.detailPhotoBoard(id));
        return "photoboard/edit";
    }
    
    @PostMapping("/boards/update")
    public String photoBoardUpdate(@ModelAttribute PhotoBoardVO bosrdvo) {
        boardservice.updatePhotoBoard(bosrdvo);
        return "redirect:/bpards";
    }
    
    @GetMapping("/download/{filename}")
    public ResponseEntity<Resource> downLoadFile(@PathVariable("filename") String filename) {
        String uploadDir = "C:\\upload";
        File file = new File(uploadDir, filename);

        if(!file.exists() || file.isFile()){
            return ResponseEntity.notFound().build();
        }
        Resource resource = new FileSystemResource(file);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                    "attachment; filename=\"" + filename + "\"")
                .body(resource);
    }
    
    
    


    
    

}
