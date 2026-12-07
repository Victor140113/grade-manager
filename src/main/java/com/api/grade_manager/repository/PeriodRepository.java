package com.api.grade_manager.repository;

import com.api.grade_manager.entity.PeriodEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PeriodRepository extends JpaRepository<PeriodEntity, Long> {

    public PeriodEntity findByIdAndGmId(Long periodId, Long gmId);
    public List<PeriodEntity> findAllByGmId(Long gmId);
}
