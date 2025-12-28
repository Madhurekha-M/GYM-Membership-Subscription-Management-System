package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Membership;
import com.examly.springapp.repository.MembershipRepository;

@Service
public class MembershipServiceImpl implements MembershipService {

    @Autowired
    private MembershipRepository repository;

    @Override
    public Membership addMembership(Membership membership) {
        return repository.save(membership);
    }

    @Override
    public Membership getMembershipById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public List<Membership> getAllMemberships() {
        return repository.findAll();
    }
}
