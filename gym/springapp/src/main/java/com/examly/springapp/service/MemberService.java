package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Member;

public interface MemberService {
    Member addMember(Member member);
    Member getMemberById(Long id);
    Member updateMember(Long id, Member member);
    List<Member> getMembersWithPagination(int page, int size);
    List<Member> getMembersByPage(int page, int size);
}
