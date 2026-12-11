package com.divank.wgputzplan.repository;

import com.divank.wgputzplan.entity.Assignment;
import com.divank.wgputzplan.entity.CleaningTask;
import com.divank.wgputzplan.entity.Flatmate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface AssignmentRepository extends JpaRepository<Assignment,Long>{
    List<Assignment> findByWeekStartAndHouseholdId(LocalDate week, Long householdId);
    long countByFlatmateAndDone(Flatmate flatmate, boolean done);
    void deleteByTask(CleaningTask task);
    void deleteByFlatmate(Flatmate flatmate);
    boolean existsByHouseholdIdAndWeekStartAndDoneTrue(Long householdId, LocalDate weekStart);
    void deleteByHouseholdIdAndWeekStart(Long householdId, LocalDate weekStart);

}
