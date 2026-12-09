package com.divank.wgputzplan.repository;

import com.divank.wgputzplan.entity.CleaningTask;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CleaningTaskRepository extends JpaRepository<CleaningTask,Long> {
    List<CleaningTask> findByHouseholdId(Long householdId);


}
