package com.example.muscletracker;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity // これがデータベースのテーブルになります
@Data   // Lombok: 自動でGetter/Setterを作ってくれる魔法のタグです
public class MuscleLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String exerciseName; // 種目名
    private Integer weight;      // 重量
    private Integer reps;        // 回数

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate date;      // 日付
}

