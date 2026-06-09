package com.human.mini.mapper;
import org.apache.ibatis.annotations.Mapper;
import com.human.mini.vo.MemberVO;

@Mapper
public interface MemberMapper {
    MemberVO findByLoginId(String loginId);
    void insertMember(MemberVO membervo);
}
