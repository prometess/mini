package com.human.mini.service;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.human.mini.mapper.MemberMapper;
import com.human.mini.vo.MemberVO;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MemberServiceImpl implements MemberService{
    private final MemberMapper memberMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void join(MemberVO membervo) {
        String encodePassword = passwordEncoder.encode(membervo.getPassword());
        membervo.setPassword(encodePassword);
        membervo.setRole("USER");
        memberMapper.insertMember(membervo);
    }

}
