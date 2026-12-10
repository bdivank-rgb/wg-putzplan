package com.divank.wgputzplan.repository;

import com.divank.wgputzplan.entity.Assignment;
import com.divank.wgputzplan.entity.Flatmate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface AssignmentRepository extends JpaRepository<Assignment,Long>{
    List<Assignment> findByWeekStartAndHouseholdId(LocalDate week, Long householdId);
    long countByFlatmateAndDone(Flatmate flatmate, boolean done);

}
