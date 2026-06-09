package com.human.mini.vo;
import lombok.Data;

@Data
public class MemberVO {
    private String loginId;
    private String name;
    private String password;
    private String address;
    private String phone;
    private String email;
    private String role;
}
