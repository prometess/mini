package com.human.mini.vo;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class PhotoFileVO {
    private Long id;
    private Long BoardId;
    private String originalName;
    private String savedName;
    private String filePath;
    private Long fileSize;
}
