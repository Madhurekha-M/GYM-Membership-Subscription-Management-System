package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Membership;

public interface MembershipService {
    Membership addMembership(Membership membership);
    Membership getMembershipById(Long id);
    List<Membership> getAllMemberships();
}
