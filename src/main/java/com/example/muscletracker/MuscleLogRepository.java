package com.example.muscletracker;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MuscleLogRepository extends JpaRepository<MuscleLog, Long> {
    // 基本的なSQL操作はここに何も書かなくてもSpringが自動提供してくれます
}
