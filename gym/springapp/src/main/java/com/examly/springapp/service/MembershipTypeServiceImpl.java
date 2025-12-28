package com.examly.springapp.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.MembershipType;
import com.examly.springapp.repository.MembershipTypeRepository;

@Service
public class MembershipTypeServiceImpl implements MembershipTypeService {

    @Autowired
    private MembershipTypeRepository repo;

    @Override
    public MembershipType add(MembershipType type) {
        return repo.save(type);
    }

    @Override
    public MembershipType update(Long id, MembershipType type) {
        MembershipType existing = repo.findById(id).orElse(null);
        if (existing != null) {
            existing.setTypeName(type.getTypeName());
            existing.setPrice(type.getPrice());
            existing.setDurationInMonths(type.getDurationInMonths());
            return repo.save(existing);
        }
        return null;
    }

    @Override
    public MembershipType getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public List<MembershipType> getAll() {
        return repo.findAll();
    }

    @Override
    public List<MembershipType> getByName(String name) {
        return repo.findByTypeName(name);
    }

    @Override
    public List<MembershipType> getByPriceRange(Double min, Double max) {
        return repo.findByPriceBetween(min, max);
    }

    @Override
    public List<MembershipType> getByPriceLessThan(Double price) {
        return repo.findByPriceLessThan(price);
    }

    @Override
    public List<MembershipType> getByDurationGreaterThan(int duration) {
        return repo.findByDurationInMonthsGreaterThan(duration);
    }
}
