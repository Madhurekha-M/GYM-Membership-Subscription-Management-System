package com.examly.springapp.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.examly.springapp.model.MembershipType;

@Repository
public interface MembershipTypeRepository extends JpaRepository<MembershipType, Long> {

    List<MembershipType> findByTypeName(String typeName);

    List<MembershipType> findByPriceBetween(Double min, Double max);

    List<MembershipType> findByPriceLessThan(Double price);

    List<MembershipType> findByDurationInMonthsGreaterThan(int duration);
}
