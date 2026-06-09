package com.human.mini.security;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.human.mini.mapper.MemberMapper;
import com.human.mini.vo.MemberVO;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService{

    private final MemberMapper memberMapper;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        MemberVO member = memberMapper.findByLoginId(username);
        if(member == null){
            throw new UsernameNotFoundException("사용자없음");
        }
        System.out.println("아이디와 비번 검증 성공");
        return new CustomUserDetails(member);
    }

}
