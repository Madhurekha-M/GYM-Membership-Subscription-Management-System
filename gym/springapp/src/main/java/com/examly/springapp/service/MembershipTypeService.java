package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.MembershipType;

public interface MembershipTypeService {
    MembershipType add(MembershipType type);
    MembershipType update(Long id, MembershipType type);
    MembershipType getById(Long id);
    List<MembershipType> getAll();
    List<MembershipType> getByName(String name);
    List<MembershipType> getByPriceRange(Double min, Double max);
    List<MembershipType> getByPriceLessThan(Double price);
    List<MembershipType> getByDurationGreaterThan(int duration);
}
