package com.student_service.studentservice.dto;

import com.course_service.courseservice.dto.Rating;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Course {

    private int id;
    private String name;
    private String instructor;
    private List<Rating> ratings=new ArrayList<>();

    public double getAveragerating(){
        if(ratings.isEmpty()) return 0;
        return ratings.stream().mapToInt(Rating::getStars).average().orElse(0);
    }
}
