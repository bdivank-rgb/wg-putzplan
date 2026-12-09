package com.divank.wgputzplan.repository;

import com.divank.wgputzplan.entity.Flatmate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FlatmateRepository extends JpaRepository<Flatmate,Long> {
    List<Flatmate> findByHouseholdId(long householdId);
}
