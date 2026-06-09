package com.human.mini.controller;
import org.springframework.stereotype.Controller;
import com.human.mini.service.MemberService;
import com.human.mini.vo.MemberVO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
@RequiredArgsConstructor
public class MemberController {
    private final MemberService memberService;

    @PostMapping("/members")
    public String join(@ModelAttribute MemberVO membervo) {
        memberService.join(membervo);
        return "redirect:/";
    }
    

}
