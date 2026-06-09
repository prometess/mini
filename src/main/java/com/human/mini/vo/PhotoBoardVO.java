package com.human.mini.vo;
import java.time.LocalDateTime;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class PhotoBoardVO {
    private Long id;
    private String name;
    private String title;
    private String description;
    private int viewCount;
    private LocalDateTime createAt;
    private LocalDateTime updateAt;
    private boolean deleted;
    private List<PhotoFileVO> flist;
}
